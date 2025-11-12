using System.Text.Json.Serialization;

namespace MonitoringApp.Models;

public class Device
{
    [JsonPropertyName("data")]
    public bool Data { get; set; }

    [JsonPropertyName("battery")]
    public bool Battery { get; set; }

    [JsonPropertyName("error")]
    public bool Error { get; set; }

    [JsonPropertyName("trigger")]
    public bool Trigger { get; set; }

    [JsonPropertyName("_id")]
    public string Id { get; set; } = string.Empty;

    [JsonPropertyName("device")]
    public string DeviceId { get; set; } = string.Empty;

    [JsonPropertyName("location")]
    public string Location { get; set; } = string.Empty;

    [JsonPropertyName("user")]
    public string User { get; set; } = string.Empty;

    [JsonPropertyName("createdAt")]
    public DateTime? CreatedAt { get; set; }

    [JsonPropertyName("__v")]
    public int Version { get; set; }
}
