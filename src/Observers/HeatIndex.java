package Observers;
import Subjects.WeatherData;

public class HeatIndex implements Observer, DisplayElement {

    private float heatIndex;
    private WeatherData weatherData;

    public HeatIndex(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registrerObserver(this);
    }
    
    @Override
    public void update(){
        float temperature = weatherData.getTemperature();
        float humidity = weatherData.getHumidity();
        // Calculate heat index based on temperature and humidity
        this.heatIndex = calculateHeatIndex(temperature, humidity);
        display();
    };

    private static final float C1 = -8.78469475556f;
    private static final float C2 = 1.61139411f;
    private static final float C3 = 2.33854883889f;
    private static final float C4 = -0.22475541f;
    private static final float C5 = -6.83783e-3f;
    private static final float C6 = -5.481717e-2f;
    private static final float C7 = 1.22874e-3f;
    private static final float C8 = 8.5282e-4f;
    private static final float C9 = -1.99e-6f;

    private float calculateHeatIndex(float T, float R) {
        return (float) (C1 + (C2 * T) + (C3 * R) + (C4 * T * R) + (C5 * (T * T)) + (C6 * (R * R)) + (C7 * (T * T) * R) + (C8 * T * (R * R)) + (C9 * (T * T) * (R * R)));
    }

    @Override
    public void display(){
        System.out.println("Heat index: " + heatIndex);
    };

}
