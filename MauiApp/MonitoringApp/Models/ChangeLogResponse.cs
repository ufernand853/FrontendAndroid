using System.Text.Json.Serialization;

namespace MonitoringApp.Models;

public class ChangeLogResponse
{
    [JsonPropertyName("cambios")]
    public List<ChangeLogEntry> Changes { get; set; } = new();
}
