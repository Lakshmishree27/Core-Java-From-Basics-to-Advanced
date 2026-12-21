/*
 * Topic       : Exception Handling
 * Program     : ThrowsKeywordDemo.java
 * Objective   : Demonstrate declaring a checked exception in a method signature
 *               using the 'throws' keyword so the caller must handle it.
 * Compile     : javac ThrowsKeywordDemo.java
 * Run         : java ThrowsKeywordDemo
 * Sample Output:
 * === Throws Keyword Demo ===
 * Reading configuration value...
 * Configuration error caught by caller: Config file 'missing_app.cfg' was not found.
 * Fallback configuration loaded.
 */

import java.io.IOException;

public class ThrowsKeywordDemo {

    // Declares that this method may throw a checked IOException
    public static String loadConfig(String fileName) throws IOException {
        System.out.println("Reading configuration value...");

        if (!fileName.equals("app.cfg")) {
            throw new IOException("Config file '" + fileName + "' was not found.");
        }

        return "mode=production";
    }

    public static void main(String[] args) {
        System.out.println("=== Throws Keyword Demo ===");

        // Caller handles the declared IOException using try-catch
        try {
            String config = loadConfig("missing_app.cfg");
            System.out.println("Loaded: " + config);
        } catch (IOException e) {
            System.out.println("Configuration error caught by caller: " + e.getMessage());
            System.out.println("Fallback configuration loaded.");
        }
    }
}
