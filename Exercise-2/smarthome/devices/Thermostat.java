package smarthome.devices;

import utils.SimpleLogger;
import java.util.ArrayList;
import java.util.List;
import smarthome.core.Observer;

public class Thermostat implements SmartDevice {
    private final String id;
    private int temperature;
    private final SimpleLogger logger = SimpleLogger.getInstance();
    private final List<Observer> observers = new ArrayList<>();

    public Thermostat(String id, int initialTemp) {
        this.id = id;
        this.temperature = initialTemp;
    }

   
    public void registerObserver(Observer o) { observers.add(o); }
    private void notifyObservers(String event, String value) {
        for (Observer o : observers) {
            o.update(id, getType(), event, value);
        }
    }

    
    @Override public String getId() { return id; }
    @Override public String getType() { return "thermostat"; }
    @Override public String getStatus() { return temperature + " degrees"; }
    @Override public void turnOn() { /* AC on logic */ }
    @Override public void turnOff() { /* AC off logic */ }
    public int getTemperature() { return temperature; }

    // State changing method that triggers Observer notification
    public void setTemperature(int newTemp) {
        if (newTemp < 50 || newTemp > 100) { // Defensive check
            logger.logError("Temperature " + newTemp + " is out of range.");
            return;
        }
        if (this.temperature != newTemp) {
            logger.log("Thermostat " + id + " set to " + newTemp + " degrees.");
            this.temperature = newTemp;
            
            // Behavioral Pattern: Notify when temperature changes
            notifyObservers("temperature_change", String.valueOf(newTemp));
        }
    }
}