package observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private double temp;
    private List<TemperatureObserver> observers = new ArrayList<>();

    public void subscribe(TemperatureObserver o){
        this.observers.add(o);
    }

    public void unsubscribe(TemperatureObserver o){
        this.observers.remove(o);
    }

    public void setTemperature(double temp){
        this.temp = temp;
        notifyObservers();
    }

    private void notifyObservers(){
        for(TemperatureObserver observer : observers){
            observer.onTemperatureChanged(this.temp);
        }
    }

    public List<TemperatureObserver> getObservers() {
        return observers;
    }

    public void setObservers(List<TemperatureObserver> observers) {
        this.observers = observers;
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }
}
