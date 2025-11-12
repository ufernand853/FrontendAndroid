using System.Collections.ObjectModel;
using System.Diagnostics;
using System.Linq;
using System.Windows.Input;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Dispatching;
using MonitoringApp.Models;
using MonitoringApp.Services;
using Application = Microsoft.Maui.Controls.Application;

namespace MonitoringApp.ViewModels;

public class DeviceLookupViewModel : BaseViewModel
{
    private readonly IDeviceService _deviceService;
    private readonly ILogService _logService;
    private readonly IAudioAlertService _audioAlertService;
    private readonly IDispatcherTimer _refreshTimer;
    private string _institutionCode = string.Empty;
    private string _institutionName = string.Empty;
    private readonly HashSet<string> _alertedDevices = new();

    public ObservableCollection<Device> Devices { get; } = new();

    public string InstitutionCode
    {
        get => _institutionCode;
        set => SetProperty(ref _institutionCode, value);
    }

    public string InstitutionName
    {
        get => _institutionName;
        set => SetProperty(ref _institutionName, value);
    }

    public ICommand SearchCommand { get; }
    public ICommand ShowChangeLogCommand { get; }

    public DeviceLookupViewModel(IDeviceService deviceService, ILogService logService, IAudioAlertService audioAlertService)
    {
        _deviceService = deviceService;
        _logService = logService;
        _audioAlertService = audioAlertService;
        SearchCommand = new Command(async () => await LoadDevicesAsync());
        ShowChangeLogCommand = new Command<Device>(async d => await ShowChangeLogAsync(d));
        _refreshTimer = Application.Current?.Dispatcher.CreateTimer() ?? throw new InvalidOperationException("No se pudo crear el temporizador");
        _refreshTimer.Interval = TimeSpan.FromSeconds(15);
        _refreshTimer.IsRepeating = true;
        _refreshTimer.Tick += async _ =>
        {
            if (!string.IsNullOrWhiteSpace(InstitutionCode))
            {
                await LoadDevicesAsync();
            }
        };
    }

    public void OnAppearing()
    {
        _refreshTimer.Start();
    }

    public void OnDisappearing()
    {
        _refreshTimer.Stop();
    }

    private async Task LoadDevicesAsync()
    {
        if (IsBusy)
        {
            return;
        }

        if (string.IsNullOrWhiteSpace(InstitutionCode))
        {
            ErrorMessage = "Por favor ingresa un código de institución";
            return;
        }

        IsBusy = true;
        ErrorMessage = null;

        try
        {
            using var cts = new CancellationTokenSource(TimeSpan.FromSeconds(20));
            var response = await _deviceService.GetDevicesAsync(InstitutionCode.Trim(), cts.Token).ConfigureAwait(false);
            MainThread.BeginInvokeOnMainThread(() =>
            {
                Devices.Clear();
            });

            if (response?.Devices is { Count: > 0 })
            {
                MainThread.BeginInvokeOnMainThread(() =>
                {
                    foreach (var device in response.Devices)
                    {
                        Devices.Add(device);
                        if (device.Trigger)
                        {
                            if (_alertedDevices.Add(device.DeviceId ?? device.Id))
                            {
                                _ = _audioAlertService.PlayAlertAsync();
                            }
                        }
                        else
                        {
                            _alertedDevices.Remove(device.DeviceId ?? device.Id);
                        }
                    }
                    InstitutionName = string.IsNullOrWhiteSpace(response.Name)
                        ? string.Empty
                        : $"Institución: {response.Name}";
                });
            }
            else
            {
                InstitutionName = string.Empty;
                ErrorMessage = "No se encontraron dispositivos";
            }
        }
        catch (Exception ex)
        {
            Debug.WriteLine(ex);
            ErrorMessage = $"Error al cargar dispositivos: {ex.Message}";
        }
        finally
        {
            IsBusy = false;
        }
    }

    private async Task ShowChangeLogAsync(Device? device)
    {
        if (device is null)
        {
            return;
        }

        try
        {
            using var cts = new CancellationTokenSource(TimeSpan.FromSeconds(15));
            var changes = await _logService.GetChangeLogAsync(device.DeviceId ?? device.Id, cts.Token).ConfigureAwait(false);
            if (Shell.Current is not null)
            {
                if (changes.Count == 0)
                {
                    await Shell.Current.DisplayAlert("Cambios", "No hay cambios disponibles", "Aceptar");
                    return;
                }

                var message = string.Join("\n\n", changes.Select(change =>
                {
                    var timestamp = change.Timestamp.ToLocalTime().ToString("dd/MM/yyyy HH:mm");
                    var parts = new List<string> { $"Fecha: {timestamp}" };
                    if (change.Changes.Trigger.HasValue)
                    {
                        parts.Add($"Trigger: {change.Changes.Trigger}");
                    }
                    if (change.Changes.Battery.HasValue)
                    {
                        parts.Add($"Batería: {change.Changes.Battery}");
                    }
                    if (change.Changes.Error.HasValue)
                    {
                        parts.Add($"Error: {change.Changes.Error}");
                    }
                    return string.Join(" | ", parts);
                }));

                await Shell.Current.DisplayAlert("Cambios del dispositivo", message, "Cerrar");
            }
        }
        catch (Exception ex)
        {
            if (Shell.Current is not null)
            {
                await Shell.Current.DisplayAlert("Error", $"No se pudo obtener los cambios: {ex.Message}", "Aceptar");
            }
        }
    }
}
