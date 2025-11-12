using MonitoringApp.Models;

namespace MonitoringApp.Services;

public interface ILogService
{
    Task<IReadOnlyList<ChangeLogEntry>> GetChangeLogAsync(string deviceId, CancellationToken cancellationToken);
}

public class LogService : ILogService
{
    private readonly ApiClient _apiClient;

    public LogService(ApiClient apiClient)
    {
        _apiClient = apiClient;
    }

    public async Task<IReadOnlyList<ChangeLogEntry>> GetChangeLogAsync(string deviceId, CancellationToken cancellationToken)
    {
        var response = await _apiClient.GetChangeLogAsync(deviceId, cancellationToken).ConfigureAwait(false);
        return response?.Changes ?? Array.Empty<ChangeLogEntry>();
    }
}
