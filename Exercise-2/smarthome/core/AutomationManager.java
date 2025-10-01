package smarthome.core;

import smarthome.devices.SmartDevice;
import smarthome.devices.Light;
import utils.SimpleLogger;

import java.util.ArrayList;
import java.util.List;

public class AutomationManager {
    private final List<Trigger> triggers = new ArrayList<>();
    private final HomeHub hub;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public AutomationManager(HomeHub hub) {
        this.hub = hub;
    }

    public void addTrigger(Trigger trigger) {
        triggers.add(trigger);
    }

    public void evaluateTriggers(String eventDeviceId, String eventDeviceType, String event, String value) {
       
        if (!event.equals("temperature_change")) return;
        
        for (Trigger t : triggers) {
            if (t.getDeviceId().equalsIgnoreCase(eventDeviceId)) {
                
                boolean conditionMet = evaluateCondition(t.getCondition(), value);
                
                if (conditionMet) {
                    logger.log("TRIGGER ACTIVATED: Condition '" + t.getCondition() + "' met!");
                    
                    
                    if (t.getAction().equalsIgnoreCase("turnoff(light1)")) {
                        SmartDevice targetDevice = hub.getRealDevice("Light1"); 
                        if (targetDevice instanceof Light) {
                            targetDevice.turnOff();
                        }
                    }
                }
            }
        }
    }
    
    
    private boolean evaluateCondition(String condition, String eventValue) {
        try {
            int eventTemp = Integer.parseInt(eventValue);
            if (condition.contains(">")) {
                int threshold = Integer.parseInt(condition.split(">")[1].trim());
                return eventTemp > threshold;
            }
        } catch (Exception e) {
            logger.logError("Error evaluating trigger condition: " + condition);
        }
        return false;
    }
}