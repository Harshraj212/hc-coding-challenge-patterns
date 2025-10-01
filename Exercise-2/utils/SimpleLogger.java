package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Gold Standard: Logging (Implemented as a Singleton)
public class SimpleLogger {
    private static SimpleLogger instance;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private SimpleLogger() {
        
    }

    
    public static SimpleLogger getInstance() {
        if (instance == null) {
            
            synchronized (SimpleLogger.class) {
                if (instance == null) {
                    instance = new SimpleLogger();
                }
            }
        }
        return instance;
    }

    // Standard Logging method
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "] INFO: " + message);
    }

    // Error Logging method
    public void logError(String message) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.err.println("[" + timestamp + "] ERROR: " + message);
    }
}