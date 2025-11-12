using System.Windows.Input;
using Microsoft.Maui.Controls;

namespace MonitoringApp.ViewModels;

public class MainViewModel
{
    public ICommand NavigateToLookupCommand { get; }
    public ICommand NavigateToApiConfigCommand { get; }

    public MainViewModel()
    {
        NavigateToLookupCommand = new Command(async () =>
        {
            if (Shell.Current is not null)
            {
                await Shell.Current.GoToAsync("deviceLookup");
            }
        });

        NavigateToApiConfigCommand = new Command(async () =>
        {
            if (Shell.Current is not null)
            {
                await Shell.Current.GoToAsync("apiConfig");
            }
        });
    }
}
