package Observers;
import Subjects.WeatherData;

public class WeatherStatistics implements Observer, DisplayElement {

    private float maxTemperature = -Float.MIN_VALUE;
    private float minTemperature = Float.MAX_VALUE;
    private float sumTemperature = 0.0f;
    private int numReadings = 0;

    private WeatherData weatherData;

    public WeatherStatistics(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }
 
    @Override
    public void update(){

        float temperature = weatherData.getTemperature();

        sumTemperature += temperature;
        numReadings++;

        if (temperature > maxTemperature) {
            maxTemperature = temperature;
        }

        if (temperature < minTemperature) {
            minTemperature = temperature;
        }

        display();
    };
    
    @Override
    public void display(){

        float averageTemperature = sumTemperature / numReadings;
        System.out.println(" > Weather statistics: ");
        System.out.println("     - Max temperature: " + maxTemperature);
        System.out.println("     - Min temperature: " + minTemperature);
        System.out.println("     - Average temperature: " + averageTemperature);
    };
}