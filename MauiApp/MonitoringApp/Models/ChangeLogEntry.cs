using System.Text.Json.Serialization;

namespace MonitoringApp.Models;

public class ChangeLogEntry
{
    [JsonPropertyName("_id")]
    public string Id { get; set; } = string.Empty;

    [JsonPropertyName("deviceId")]
    public string DeviceId { get; set; } = string.Empty;

    [JsonPropertyName("changes")]
    public ChangeValues Changes { get; set; } = new();

    [JsonPropertyName("timestamp")]
    public DateTime Timestamp { get; set; }

    public class ChangeValues
    {
        [JsonPropertyName("trigger")]
        public int? Trigger { get; set; }

        [JsonPropertyName("battery")]
        public int? Battery { get; set; }

        [JsonPropertyName("error")]
        public int? Error { get; set; }
    }
}
