package smarthome.proxy;

import smarthome.devices.*;
import utils.SimpleLogger;

// Structural Pattern: Proxy
public class DeviceAccessProxy implements IAccessibleDevice {
    private final SmartDevice realDevice;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public DeviceAccessProxy(SmartDevice device) {
        this.realDevice = device;
    }

    private boolean checkAccess() {
        // Simple access check (can be enhanced with user authentication)
        logger.log("Proxy: Verifying access for " + realDevice.getId());
        return true; 
    }

    @Override public String getId() { return realDevice.getId(); }
    @Override public String getType() { return realDevice.getType(); }
    @Override public String getStatus() { return realDevice.getStatus(); }

    // Proxy controls access to the real device's methods
    @Override
    public void safeTurnOn() {
        if (checkAccess()) {
            realDevice.turnOn();
        }
    }

    @Override
    public void safeTurnOff() {
        if (checkAccess()) {
            realDevice.turnOff();
        }
    }

    @Override
    public void executeAction(String action, String value) {
        if (!checkAccess()) return;
        
        // Proxy delegates specific actions after authentication
        if (realDevice.getType().equalsIgnoreCase("thermostat") && action.equalsIgnoreCase("set_temp")) {
            try {
                int temp = Integer.parseInt(value);
                ((Thermostat) realDevice).setTemperature(temp);
            } catch (NumberFormatException e) {
                logger.logError("Proxy: Invalid temperature value provided.");
            }
        } else if (realDevice.getType().equalsIgnoreCase("doorlock")) {
             if (action.equalsIgnoreCase("lock")) {
                 ((DoorLock) realDevice).lock();
             } else if (action.equalsIgnoreCase("unlock")) {
                 ((DoorLock) realDevice).unlock();
             }
        } else {
             logger.log("Proxy: Action " + action + " not supported for " + realDevice.getType());
        }
    }
}