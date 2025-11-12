using MonitoringApp.ViewModels;

namespace MonitoringApp.Views;

public partial class DeviceLookupPage : ContentPage
{
    private readonly DeviceLookupViewModel _viewModel;

    public DeviceLookupPage(DeviceLookupViewModel viewModel)
    {
        InitializeComponent();
        BindingContext = _viewModel = viewModel;
    }

    protected override void OnAppearing()
    {
        base.OnAppearing();
        _viewModel.OnAppearing();
    }

    protected override void OnDisappearing()
    {
        base.OnDisappearing();
        _viewModel.OnDisappearing();
    }
}
