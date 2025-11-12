using MonitoringApp.ViewModels;

namespace MonitoringApp.Views;

public partial class ApiConfigPage : ContentPage
{
    private readonly ApiConfigViewModel _viewModel;

    public ApiConfigPage(ApiConfigViewModel viewModel)
    {
        InitializeComponent();
        BindingContext = _viewModel = viewModel;
    }

    protected override async void OnAppearing()
    {
        base.OnAppearing();
        await _viewModel.InitializeAsync();
    }
}
