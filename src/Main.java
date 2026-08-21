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
        weatherData.setMeasurements(85, 65, 1013);

        System.out.println("Second measurements: ");
        weatherData.setMeasurements(90, 55, 1012);

        System.out.println("Third measurements: ");
        weatherData.setMeasurements(78, 80, 1011);
    }
}