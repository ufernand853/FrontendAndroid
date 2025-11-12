using System.Windows.Input;
using Microsoft.Maui.Controls;
using MonitoringApp.Services;

namespace MonitoringApp.ViewModels;

public class ApiConfigViewModel : BaseViewModel
{
    private readonly ApiConfigurationService _configService;
    private string _baseUrl = string.Empty;

    public string BaseUrl
    {
        get => _baseUrl;
        set => SetProperty(ref _baseUrl, value);
    }

    public ICommand SaveCommand { get; }

    public ApiConfigViewModel(ApiConfigurationService configService)
    {
        _configService = configService;
        SaveCommand = new Command(async () => await SaveAsync());
    }

    public async Task InitializeAsync()
    {
        BaseUrl = await _configService.GetBaseUrlAsync().ConfigureAwait(false);
    }

    private async Task SaveAsync()
    {
        try
        {
            await _configService.SetBaseUrlAsync(BaseUrl).ConfigureAwait(false);
            if (Shell.Current is not null)
            {
                await Shell.Current.DisplayAlert("Configuración", "URL guardada correctamente", "Aceptar");
                await Shell.Current.GoToAsync("..");
            }
        }
        catch (Exception ex)
        {
            if (Shell.Current is not null)
            {
                await Shell.Current.DisplayAlert("Error", ex.Message, "Aceptar");
            }
        }
    }
}
