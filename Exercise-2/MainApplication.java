import smarthome.ui.ConsoleUI;


public class MainApplication {
    public static void main(String[] args) {
        
        System.out.println("-------------------------------------------------");
        System.out.println("  Exercise 2");
        System.out.println("  Launching Smart Home System (Long-Running Console App)");
        System.out.println("-------------------------------------------------");
        
       
        ConsoleUI app = new ConsoleUI();
        app.start();
    }
}