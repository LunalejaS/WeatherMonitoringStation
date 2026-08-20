package Observers;
import Subjects.WeatherData;

public class SimpleForecast implements Observer, DisplayElement {

    private float currentPressure;
    private float lastPressure;
    private float currentTemperature;
    private float lastTemperature;
    private float currentHumidity;
    private float lastHumidity;

    private WeatherData weatherData;

    public SimpleForecast(WeatherData weatherData) {
        this.weatherData = weatherData;

        float pressure = weatherData.getPressure();
        float temperature = weatherData.getTemperature();
        float humidity = weatherData.getHumidity();

        currentPressure = pressure;
        lastPressure = pressure;

        currentTemperature = temperature;
        lastTemperature = temperature;

        currentHumidity = humidity;
        lastHumidity = humidity;

        weatherData.registrerObserver(this);
    }
    
    @Override
    public void update(){
        lastPressure = currentPressure;
        lastTemperature = currentTemperature;
        lastHumidity = currentHumidity;

        currentPressure = weatherData.getPressure();
        currentTemperature = weatherData.getTemperature();
        currentHumidity = weatherData.getHumidity();
        
        display();
    };
    
    @Override
    public void display(){
        System.out.println(" > Simple forecast: ");
        if (currentPressure > lastPressure) {
            System.out.println("     - Pressure is rising, good weather is coming.");
        } else if (currentPressure < lastPressure) {
            System.out.println("     - Pressure is falling, bad weather is coming.");
        } else {
            System.out.println("     - Pressure is stable, more of the same.");
        }

        if (currentTemperature > lastTemperature) {
            System.out.println("     - Temperature is rising, good weather is coming.");
        } else if (currentTemperature < lastTemperature) {
            System.out.println("     - Temperature is falling, bad weather is coming.");
        } else {
            System.out.println("     - Temperature is stable, more of the same.");
        }

        if (currentHumidity > lastHumidity) {
            System.out.println("     - Humidity is rising, bad weather is coming.");
        } else if (currentHumidity < lastHumidity) {
            System.out.println("     - Humidity is falling, good weather is coming.");
        } else {
            System.out.println("     - Humidity is stable, more of the same.");
        }
    };
}