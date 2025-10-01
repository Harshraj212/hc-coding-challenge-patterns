package smarthome.ui;

import smarthome.core.HomeHub;
import smarthome.proxy.IAccessibleDevice;
import utils.SimpleLogger;

import java.util.Scanner;

public class ConsoleUI {
    private final HomeHub hub = HomeHub.getInstance();
    private final Scanner scanner = new Scanner(System.in);
    private boolean isRunning = true; // Controlled loop flag
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public void start() {
        // Initialization (Must occur before the loop starts)
        hub.addDevice("light", "Light1");
        hub.addDevice("thermostat", "Thermostat1");
        hub.addDevice("doorlock", "Lock1");
        
        // Example Automation Trigger
        hub.addTrigger("Thermostat1", "temperature > 75", "turnOff(Light1)");
        logger.log("Automation rule set: If Thermostat1 > 75, turn off Light1.");

        while (isRunning) {
            displayMenu();
            processCommand();
        }
        System.out.println("Smart Home System shutting down.");
    }

    private void displayMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Turn Device ON/OFF");
        System.out.println("2. Set Thermostat Temp");
        System.out.println("3. View Device Status");
        System.out.println("4. Add New Device");
        System.out.println("0. Exit");
        System.out.print("Enter command: ");
    }
    
    private void processCommand() {
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        
        if (parts.length == 0) return;

        try {
            String cmd = parts[0].toLowerCase();
            int commandNumber = -1;

            // 1. Try to parse input as a number (Menu selection)
            try {
                commandNumber = Integer.parseInt(cmd);
            } catch (NumberFormatException e) {
                // Ignore, proceed to check text commands
            }

            if (commandNumber != -1) {
                // Handle the numeric menu selection
                switch (commandNumber) {
                    case 1:
                        handleToggleInput();
                        break;
                    case 2:
                        handleSetTempInput();
                        break;
                    case 3:
                        handleViewStatusInput();
                        break;
                    case 4:
                        handleAddDeviceInput();
                        break;
                    case 0:
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Invalid menu number. Please try again.");
                }
            } else {
                // 2. Treat input as a direct text command (turnon Light1)
                switch (cmd) {
                    case "turnon":
                    case "turnoff":
                        handleToggleCommand(parts, cmd);
                        break;
                    case "set_temp":
                        handleSetTemp(parts);
                        break;
                    case "status":
                        handleViewStatus(parts);
                        break;
                    case "add":
                        handleAddDevice(parts);
                        break;
                    default:
                        System.out.println("Unknown text command. Please try again.");
                }
            }
        } catch (Exception e) {
            logger.logError("A general error occurred: " + e.getMessage());
            System.out.println("Command failed. Check log for details.");
        }
    }

    // --- NEW GUIDED INPUT METHODS (Called by numeric menu selections) ---

    private void handleToggleInput() {
        System.out.print("Enter action (on/off) and Device ID (e.g., on Light1): ");
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        
        if (parts.length != 2) {
            System.out.println("Invalid format. Usage: [on/off] [Device ID]");
            return;
        }
        
        String action = parts[0].toLowerCase();
        
        if (action.equals("on")) {
            handleToggleCommand(new String[]{"turnon", parts[1]}, "turnon");
        } else if (action.equals("off")) {
            handleToggleCommand(new String[]{"turnoff", parts[1]}, "turnoff");
        } else {
            System.out.println("Invalid action. Must be 'on' or 'off'.");
        }
    }

    private void handleSetTempInput() {
        System.out.print("Enter Thermostat ID and new temperature (e.g., Thermostat1 78): ");
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        
        if (parts.length != 2) {
            System.out.println("Invalid format. Usage: [Thermostat ID] [Temp]");
            return;
        }
        // Reconstruct command array: ["set_temp", DeviceId, Temp]
        handleSetTemp(new String[]{"set_temp", parts[0], parts[1]}); 
    }

    private void handleViewStatusInput() {
        System.out.print("Enter Device ID to view status (e.g., Light1): ");
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        
        if (parts.length != 1) {
            System.out.println("Invalid format. Usage: [Device ID]");
            return;
        }
        // Reconstruct command array: ["status", DeviceId]
        handleViewStatus(new String[]{"status", parts[0]});
    }

    private void handleAddDeviceInput() {
        System.out.print("Enter new device type and ID (e.g., light Light2): ");
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        
        if (parts.length != 2) {
            System.out.println("Invalid format. Usage: [TYPE] [ID]");
            return;
        }
        // Reconstruct command array: ["add", Type, ID]
        handleAddDevice(new String[]{"add", parts[0], parts[1]});
    }

    // --- ORIGINAL COMMAND HANDLERS (Used by both numeric and text input) ---

    private void handleToggleCommand(String[] parts, String cmd) {
        if (parts.length < 2) {
            System.out.println("Usage: " + cmd + " [DeviceId]");
            return;
        }
        IAccessibleDevice device = hub.getDevice(parts[1]);
        if (device == null) {
            System.out.println("Error: Device not found.");
            return;
        }

        if (cmd.equals("turnon")) device.safeTurnOn();
        else if (cmd.equals("turnoff")) device.safeTurnOff();
    }

    private void handleSetTemp(String[] parts) {
        if (parts.length < 3) {
            System.out.println("Usage: set_temp [DeviceId] [Temp]");
            return;
        }
        IAccessibleDevice device = hub.getDevice(parts[1]);
        if (device == null || !device.getType().equalsIgnoreCase("thermostat")) {
            System.out.println("Error: Device not found or is not a thermostat.");
            return;
        }
        // Action is executed via the Proxy
        device.executeAction("set_temp", parts[2]);
    }
    
    private void handleViewStatus(String[] parts) {
        if (parts.length < 2) {
            System.out.println("Usage: status [DeviceId]");
            return;
        }
        IAccessibleDevice device = hub.getDevice(parts[1]);
        if (device == null) {
            System.out.println("Error: Device not found.");
            return;
        }
        System.out.println("Status for " + device.getId() + " (" + device.getType() + "): " + device.getStatus());
    }

    private void handleAddDevice(String[] parts) {
        if (parts.length < 3) {
            System.out.println("Usage: add [TYPE] [ID]. Types: light, thermostat, doorlock");
            return;
        }
        String type = parts[1];
        String id = parts[2];
        
        try {
            IAccessibleDevice device = hub.addDevice(type, id);
            if (device != null) {
                 System.out.println("SUCCESS: Device " + id + " added via Factory.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage()); 
        }
    }
}