package Subjects;

import Observers.Observer;
import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject {
    
    // Attributes
    private List<Observer> observers;
    
    private float temperature;
    private float humidity;
    private float pressure;
    
    public WeatherData(){
        observers = new ArrayList<>();
    }
    
    // Getters
    public Float getTemperature(){
        return temperature;
    }
    
    public Float getHumidity(){
        return humidity;
    }
    
    public Float getPressure(){
        return pressure;
    }

    @Override
    public void registrerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    public void measurementsChanged(){
        notifyObservers();
    }

    public void setMeasurements(float temperature, float humidity, float pressure){
        // Update the data
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        // Notify the observers that the data has changed
        measurementsChanged();
    }
}