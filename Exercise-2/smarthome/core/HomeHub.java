package smarthome.core;

import smarthome.devices.SmartDevice;
import smarthome.proxy.IAccessibleDevice;
import smarthome.proxy.DeviceAccessProxy;
import smarthome.factory.DeviceFactory;
import utils.SimpleLogger;

import java.util.HashMap;
import java.util.Map;


public class HomeHub implements Observer {
    private static HomeHub instance;
    private final Map<String, SmartDevice> realDevices = new HashMap<>();
    private final Map<String, IAccessibleDevice> publicDevices = new HashMap<>();
    private final DeviceFactory factory = new DeviceFactory();
    private final AutomationManager automationManager = new AutomationManager(this);
    private final SimpleLogger logger = SimpleLogger.getInstance();

    private HomeHub() {
        logger.log("Smart Home Hub initialized (Singleton).");
    }

    public static synchronized HomeHub getInstance() {
        if (instance == null) {
            instance = new HomeHub();
        }
        return instance;
    }

 
    public IAccessibleDevice addDevice(String type, String id) {
        if (realDevices.containsKey(id)) {
            logger.logError("Device ID already exists: " + id);
            return null;
        }
        
        SmartDevice realDevice = factory.createDevice(type, id);
        realDevices.put(id, realDevice);
        
        IAccessibleDevice proxy = new DeviceAccessProxy(realDevice);
        publicDevices.put(id, proxy);

        if (realDevice instanceof smarthome.devices.Thermostat) {
            ((smarthome.devices.Thermostat) realDevice).registerObserver(this); 
        }

        logger.log("New device added: " + type + " (" + id + ")");
        return proxy;
    }
    
    public IAccessibleDevice getDevice(String id) {
        return publicDevices.get(id); 
    }
  
    public SmartDevice getRealDevice(String id) {
        return realDevices.get(id); 
    }

   
    public void addTrigger(String deviceId, String condition, String action) {
        automationManager.addTrigger(new Trigger(deviceId, condition, action));
        logger.log("New automation trigger added.");
    }

    @Override
    public void update(String deviceId, String deviceType, String event, String value) {
        logger.log("HUB RECEIVED EVENT: " + deviceType + " " + deviceId + " -> " + event + ": " + value);
        automationManager.evaluateTriggers(deviceId, deviceType, event, value);
    }
}