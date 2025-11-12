using Microsoft.Maui.Storage;

namespace MonitoringApp.Services;

public class ApiConfigurationService
{
    private const string PreferenceKey = "api_base_url";
    private const string DefaultUrl = "http://192.168.24.52:5000/api/";

    public Task<string> GetBaseUrlAsync()
    {
        var url = Preferences.Get(PreferenceKey, DefaultUrl);
        return Task.FromResult(url);
    }

    public Task SetBaseUrlAsync(string url)
    {
        if (string.IsNullOrWhiteSpace(url))
        {
            throw new ArgumentException("URL inválida", nameof(url));
        }

        Preferences.Set(PreferenceKey, url.Trim());
        return Task.CompletedTask;
    }
}
