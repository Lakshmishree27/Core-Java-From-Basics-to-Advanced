/*
 * Topic       : File Handling
 * Program     : BufferedWriterDemo.java
 * Objective   : Demonstrate efficient buffered text writing using BufferedWriter
 *               wrapping a FileWriter, including newLine() and try-with-resources.
 * Compile     : javac BufferedWriterDemo.java
 * Run         : java BufferedWriterDemo
 * Sample Output:
 * === BufferedWriter Demo ===
 * Successfully wrote 4 lines to sample_buffered_write.txt
 * --- Verifying Written Content ---
 * Core Java BufferedWriter Demo
 * Line A: Buffering reduces disk I/O operations.
 * Line B: Always use newLine() for platform-independent line breaks.
 * Line C: try-with-resources flushes and closes automatically.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class BufferedWriterDemo {

    private static final String FILE_NAME = "sample_buffered_write.txt";

    public static void main(String[] args) {
        System.out.println("=== BufferedWriter Demo ===");

        List<String> linesToWrite = Arrays.asList(
            "Core Java BufferedWriter Demo",
            "Line A: Buffering reduces disk I/O operations.",
            "Line B: Always use newLine() for platform-independent line breaks.",
            "Line C: try-with-resources flushes and closes automatically."
        );

        try {
            // Write lines efficiently with BufferedWriter
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                for (String line : linesToWrite) {
                    writer.write(line);
                    writer.newLine(); // OS-independent newline
                }
            }
            System.out.println("Successfully wrote " + linesToWrite.size() + " lines to " + FILE_NAME);

            // Read back and display written content
            System.out.println("--- Verifying Written Content ---");
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing file with BufferedWriter: " + e.getMessage());
        }
    }
}
