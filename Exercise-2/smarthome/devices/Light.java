package smarthome.devices;

import utils.SimpleLogger;

public class Light implements SmartDevice {
    private final String id;
    private boolean isOn = false;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public Light(String id) { this.id = id; }
    @Override public String getId() { return id; }
    @Override public String getType() { return "light"; }
    @Override public String getStatus() { return isOn ? "On" : "Off"; }

    @Override
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            logger.log("Light " + id + " turned On.");
        }
    }
    @Override
    public void turnOff() {
        if (isOn) {
            isOn = false;
            logger.log("Light " + id + " turned Off.");
        }
    }
}