package smarthome.devices;

public interface SmartDevice {
    String getId();
    String getType();
    void turnOn();
    void turnOff();
    String getStatus();
}