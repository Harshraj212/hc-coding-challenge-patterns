package smarthome.core;

public class Trigger {
    private final String deviceId;
    private final String condition;
    private final String action;

    public Trigger(String deviceId, String condition, String action) {
        this.deviceId = deviceId;
        this.condition = condition;
        this.action = action;
    }

    public String getDeviceId() { return deviceId; }
    public String getCondition() { return condition; }
    public String getAction() { return action; }
}