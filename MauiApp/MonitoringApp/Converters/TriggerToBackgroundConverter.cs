using System.Globalization;
using Microsoft.Maui.Controls;

namespace MonitoringApp.Converters;

public class TriggerToBackgroundConverter : IValueConverter
{
    public object Convert(object? value, Type targetType, object? parameter, CultureInfo culture)
    {
        if (value is bool isTriggered && isTriggered)
        {
            return Colors.LightCoral;
        }

        return Colors.White;
    }

    public object ConvertBack(object? value, Type targetType, object? parameter, CultureInfo culture)
        => throw new NotSupportedException();
}
