import Subjects.WeatherData;
import Observers.CurrentConditions;
import Observers.OnlyPressure;
import Observers.WeatherStatistics;
import Observers.SimpleForecast;
import Observers.HeatIndex;

public class Main {

    public static void main(String[] args) {

        WeatherData weatherData = new WeatherData();

        CurrentConditions currentConditions = new CurrentConditions(weatherData);
        OnlyPressure onlyPressure = new OnlyPressure(weatherData);
        WeatherStatistics weatherStatistics = new WeatherStatistics(weatherData);
        SimpleForecast simpleForecast = new SimpleForecast(weatherData);
        HeatIndex heatIndex = new HeatIndex(weatherData);

        System.out.println("First measurements: ");
        weatherData.setMeasurements(30, 65, 1013);

        System.out.println("Second measurements: ");
        weatherData.setMeasurements(32, 70, 1012);

        System.out.println("Third measurements: ");
        weatherData.setMeasurements(28, 90, 1011);
    }
}