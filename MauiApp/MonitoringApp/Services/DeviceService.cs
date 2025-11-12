using MonitoringApp.Models;

namespace MonitoringApp.Services;

public interface IDeviceService
{
    Task<UserResponse?> GetDevicesAsync(string code, CancellationToken cancellationToken);
}

public class DeviceService : IDeviceService
{
    private readonly ApiClient _apiClient;

    public DeviceService(ApiClient apiClient)
    {
        _apiClient = apiClient;
    }

    public Task<UserResponse?> GetDevicesAsync(string code, CancellationToken cancellationToken)
        => _apiClient.GetDevicesByInstitutionAsync(code, cancellationToken);
}
