package smarthome.factory;

import smarthome.devices.*;

// Creational Pattern: Factory Method
public class DeviceFactory {
    
    public SmartDevice createDevice(String type, String id) throws IllegalArgumentException {
        switch (type.toLowerCase()) {
            case "light":
                return new Light(id);
            case "thermostat":
                return new Thermostat(id, 70); // Default temp 70
            case "doorlock":
                return new DoorLock(id);
            default:
                throw new IllegalArgumentException("Unknown device type: " + type);
        }
    }
}