/*
 * Topic       : Exception Handling
 * Program     : CheckedExceptionsDemo.java
 * Objective   : Demonstrate handling checked exceptions (FileNotFoundException,
 *               IOException, and ClassNotFoundException) safely using try-catch.
 * Compile     : javac CheckedExceptionsDemo.java
 * Run         : java CheckedExceptionsDemo
 * Sample Output:
 * === Checked Exceptions Demo ===
 * 1. Caught FileNotFoundException: non_existent_notes.txt (The system cannot find the file specified)
 * 2. Caught ClassNotFoundException: com.example.UnknownDriver
 * 3. Caught IOException: Simulated network read timeout.
 * Note: Checked exceptions are verified by the compiler at compile time.
 */

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckedExceptionsDemo {

    // Helper method simulating a checked IOException
    public static void simulateNetworkRead() throws IOException {
        throw new IOException("Simulated network read timeout.");
    }

    public static void main(String[] args) {
        System.out.println("=== Checked Exceptions Demo ===");

        // 1. FileNotFoundException (subclass of IOException)
        try (FileInputStream fis = new FileInputStream("non_existent_notes.txt")) {
            System.out.println("File opened successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("1. Caught FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("1. Caught IOException while closing: " + e.getMessage());
        }

        // 2. ClassNotFoundException
        try {
            Class.forName("com.example.UnknownDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("2. Caught ClassNotFoundException: " + e.getMessage());
        }

        // 3. IOException
        try {
            simulateNetworkRead();
        } catch (IOException e) {
            System.out.println("3. Caught IOException: " + e.getMessage());
        }

        System.out.println("Note: Checked exceptions are verified by the compiler at compile time.");
    }
}
