using System.IO;
using Microsoft.Maui.Storage;
using Plugin.Maui.Audio;

namespace MonitoringApp.Services;

public interface IAudioAlertService
{
    Task PlayAlertAsync(CancellationToken cancellationToken = default);
}

public class AudioAlertService : IAudioAlertService
{
    private readonly IAudioManager _audioManager;
    private IAudioPlayer? _player;
    private const string AlertAssetName = "alert_sound.mp3";

    public AudioAlertService()
    {
        _audioManager = AudioManager.Current;
    }

    public async Task PlayAlertAsync(CancellationToken cancellationToken = default)
    {
        if (_player is { IsPlaying: true })
        {
            return;
        }

        await StopAsync().ConfigureAwait(false);

        Stream? packageStream = null;

        try
        {
            packageStream = await FileSystem.OpenAppPackageFileAsync(AlertAssetName).ConfigureAwait(false);
        }
        catch (FileNotFoundException)
        {
            return;
        }

        using (packageStream)
        {
            var memoryStream = new MemoryStream();
            await packageStream.CopyToAsync(memoryStream, cancellationToken).ConfigureAwait(false);
            memoryStream.Position = 0;
            _player = _audioManager.CreatePlayer(memoryStream);
            _player.PlaybackEnded += OnPlaybackEnded;
            _player.Play();
        }
    }

    private void OnPlaybackEnded(object? sender, EventArgs e)
    {
        if (_player is not null)
        {
            _player.PlaybackEnded -= OnPlaybackEnded;
            _player.Stop();
            _player.Dispose();
            _player = null;
        }
    }

    private Task StopAsync()
    {
        if (_player is not null)
        {
            _player.PlaybackEnded -= OnPlaybackEnded;
            _player.Stop();
            _player.Dispose();
            _player = null;
        }

        return Task.CompletedTask;
    }
}
