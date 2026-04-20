import java.util.ArrayList; // Import ArrayList for dynamic storage 
import java.util.List;      // Import List interface for abstraction

/**
 * Train Consist Management App
 * UC1: Initialize Train and Display Consist Summary
 */
public class TrainApp {

    // Main Method: The entry point of the Java application [cite: 125]
    public static void main(String[] args) {
        
        // 1. Print Welcome Message [cite: 117]
        System.out.println("=== Train Consist Management App ===");
        
        // 2. Dynamic Initialization of the Train Consist 
        // We use List interface with ArrayList implementation for flexibility.
        // This will hold bogies dynamically as the train grows.
        List<String> trainConsist = new ArrayList<>();
        
        // 3. Train Consist Initialization logic [cite: 118]
        System.out.println("Initializing train consist...");
        
        // 4. Display Initial Bogie Count [cite: 121]
        // Using size() to show the count of the empty list.
        System.out.println("Initial Bogie Count: " + trainConsist.size());
        
        // 5. Program continuation message
        System.out.println("System ready for bogie attachment.");
    }
}