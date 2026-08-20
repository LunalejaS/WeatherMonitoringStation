package Observers;
import Subjects.WeatherData;

public class OnlyPressure implements Observer, DisplayElement {
    
    private float pressure;
    private WeatherData weatherData;

    public OnlyPressure(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registrerObserver(this);
    }

    @Override
    public void update(){
        // In this case the data of temperature and humidity is not relevant, so we will only get the pressure data from the WeatherData object
        this.pressure = weatherData.getPressure();
        display();
    };
    
    @Override
    public void display(){
        System.out.println("Current pressure: " + pressure);
    };
    
}
