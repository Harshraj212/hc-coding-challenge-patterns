package smarthome.proxy;

public interface IAccessibleDevice {
    String getId();
    String getType();
    void safeTurnOn();
    void safeTurnOff();
    String getStatus();
    void executeAction(String action, String value);
}