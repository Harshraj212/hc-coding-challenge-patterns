package smarthome.devices;

import utils.SimpleLogger;

public class DoorLock implements SmartDevice {
    private final String id;
    private boolean isLocked = true;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public DoorLock(String id) { this.id = id; }
    @Override public String getId() { return id; }
    @Override public String getType() { return "doorlock"; }
    @Override public String getStatus() { return isLocked ? "Locked" : "Unlocked"; }

    @Override public void turnOn() { lock(); } 
    @Override public void turnOff() { unlock(); } 
    
    public void lock() {
        if (!isLocked) {
            isLocked = true;
            logger.log("DoorLock " + id + " is Locked.");
        }
    }
    public void unlock() {
        if (isLocked) {
            isLocked = false;
            logger.log("DoorLock " + id + " is Unlocked.");
        }
    }
}