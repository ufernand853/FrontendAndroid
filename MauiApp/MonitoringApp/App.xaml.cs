using MonitoringApp.Views;

namespace MonitoringApp;

public partial class App : Application
{
    public App()
    {
        InitializeComponent();
        Routing.RegisterRoute("deviceLookup", typeof(DeviceLookupPage));
        Routing.RegisterRoute("apiConfig", typeof(ApiConfigPage));
        MainPage = new AppShell();
    }
}
