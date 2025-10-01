package smarthome.core;

public interface Observer {
    void update(String deviceId, String deviceType, String event, String value);
}