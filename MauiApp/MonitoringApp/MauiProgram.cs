using CommunityToolkit.Maui;
using Microsoft.Extensions.Logging;
using MonitoringApp.Services;
using MonitoringApp.ViewModels;
using MonitoringApp.Views;

namespace MonitoringApp;

public static class MauiProgram
{
    public static MauiApp CreateMauiApp()
    {
        var builder = MauiApp.CreateBuilder();
        builder
            .UseMauiApp<App>()
            .UseMauiCommunityToolkit();

        builder.Services.AddSingleton<ApiConfigurationService>();
        builder.Services.AddSingleton<ApiClient>();
        builder.Services.AddSingleton<IDeviceService, DeviceService>();
        builder.Services.AddSingleton<ILogService, LogService>();
        builder.Services.AddSingleton<IAudioAlertService, AudioAlertService>();

        builder.Services.AddSingleton<MainViewModel>();
        builder.Services.AddTransient<DeviceLookupViewModel>();
        builder.Services.AddTransient<ApiConfigViewModel>();

        builder.Services.AddSingleton<MainPage>();
        builder.Services.AddTransient<DeviceLookupPage>();
        builder.Services.AddTransient<ApiConfigPage>();

#if DEBUG
        builder.Logging.AddDebug();
#endif

        return builder.Build();
    }
}
