using System.Text.Json;
using MonitoringApp.Models;

namespace MonitoringApp.Services;

public class ApiClient
{
    private readonly HttpClient _httpClient;
    private readonly ApiConfigurationService _configService;
    private static readonly JsonSerializerOptions JsonOptions = new()
    {
        PropertyNamingPolicy = JsonNamingPolicy.CamelCase,
        PropertyNameCaseInsensitive = true
    };

    public ApiClient(ApiConfigurationService configService)
    {
        _configService = configService;
        _httpClient = new HttpClient
        {
            Timeout = TimeSpan.FromSeconds(15)
        };
    }

    private async Task<string> GetBaseUrlAsync()
    {
        var baseUrl = await _configService.GetBaseUrlAsync().ConfigureAwait(false);
        return baseUrl.TrimEnd('/') + "/";
    }

    public async Task<UserResponse?> GetDevicesByInstitutionAsync(string institutionCode, CancellationToken cancellationToken)
    {
        var baseUrl = await GetBaseUrlAsync().ConfigureAwait(false);
        var requestUrl = new Uri(new Uri(baseUrl), $"users/code/{Uri.EscapeDataString(institutionCode)}");
        using var request = new HttpRequestMessage(HttpMethod.Get, requestUrl);
        var response = await _httpClient.SendAsync(request, cancellationToken).ConfigureAwait(false);
        response.EnsureSuccessStatusCode();
        await using var stream = await response.Content.ReadAsStreamAsync(cancellationToken).ConfigureAwait(false);
        return await JsonSerializer.DeserializeAsync<UserResponse>(stream, JsonOptions, cancellationToken).ConfigureAwait(false);
    }

    public async Task<ChangeLogResponse?> GetChangeLogAsync(string deviceId, CancellationToken cancellationToken)
    {
        var baseUrl = await GetBaseUrlAsync().ConfigureAwait(false);
        if (!baseUrl.Contains("/api/", StringComparison.OrdinalIgnoreCase))
        {
            baseUrl = baseUrl.TrimEnd('/') + "/api/";
        }

        var requestUrl = new Uri(new Uri(baseUrl), $"historial/cambios/{Uri.EscapeDataString(deviceId)}");
        using var request = new HttpRequestMessage(HttpMethod.Get, requestUrl);
        var response = await _httpClient.SendAsync(request, cancellationToken).ConfigureAwait(false);
        response.EnsureSuccessStatusCode();
        await using var stream = await response.Content.ReadAsStreamAsync(cancellationToken).ConfigureAwait(false);
        return await JsonSerializer.DeserializeAsync<ChangeLogResponse>(stream, JsonOptions, cancellationToken).ConfigureAwait(false);
    }
}
