import smarthome.ui.ConsoleUI;

// This is the SINGLE application entry point for the long-running application (Exercise 2)
public class MainApplication {
    public static void main(String[] args) {
        
        System.out.println("-------------------------------------------------");
        System.out.println("  HC-2025-26 CODING ASSIGNMENT: Exercise 2");
        System.out.println("  Launching Smart Home System (Long-Running Console App)");
        System.out.println("-------------------------------------------------");
        
        // Launch the Console UI for the Smart Home System
        ConsoleUI app = new ConsoleUI();
        app.start();
    }
}