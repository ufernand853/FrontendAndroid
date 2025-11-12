using System.Globalization;
using Microsoft.Maui.Controls;

namespace MonitoringApp.Converters;

public class BooleanToTextConverter : IValueConverter
{
    public object Convert(object? value, Type targetType, object? parameter, CultureInfo culture)
    {
        if (parameter is not string mapping)
        {
            return value?.ToString() ?? string.Empty;
        }

        var parts = mapping.Split(';');
        if (parts.Length < 2)
        {
            return value?.ToString() ?? string.Empty;
        }

        var truthy = parts[0];
        var falsy = parts[1];
        return value is bool flag && flag ? truthy : falsy;
    }

    public object ConvertBack(object? value, Type targetType, object? parameter, CultureInfo culture)
        => throw new NotSupportedException();
}
