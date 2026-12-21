/*
 * Topic       : File Handling
 * Program     : FileWriterDemo.java
 * Objective   : Demonstrate writing to a text file with FileWriter in both
 *               overwrite mode (default) and append mode (true flag).
 * Compile     : javac FileWriterDemo.java
 * Run         : java FileWriterDemo
 * Sample Output:
 * === FileWriter Demo (Overwrite vs Append) ===
 * Overwrite mode completed.
 * Append mode completed.
 * --- Final File Contents ---
 * Line 1: Created in overwrite mode.
 * Line 2: Added using append mode.
 */

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {

    private static final String FILE_NAME = "sample_filewriter.txt";

    public static void main(String[] args) {
        System.out.println("=== FileWriter Demo (Overwrite vs Append) ===");

        try {
            // 1. Overwrite mode: second argument false (or omitted) replaces file content
            try (FileWriter writer = new FileWriter(FILE_NAME, false)) {
                writer.write("Line 1: Created in overwrite mode.\n");
            }
            System.out.println("Overwrite mode completed.");

            // 2. Append mode: second argument true preserves existing content and adds to the end
            try (FileWriter appender = new FileWriter(FILE_NAME, true)) {
                appender.write("Line 2: Added using append mode.\n");
            }
            System.out.println("Append mode completed.");

            // Verify final contents
            System.out.println("--- Final File Contents ---");
            try (FileReader reader = new FileReader(FILE_NAME)) {
                int ch;
                while ((ch = reader.read()) != -1) {
                    System.out.print((char) ch);
                }
            }
        } catch (IOException e) {
            System.out.println("FileWriter error: " + e.getMessage());
        }
    }
}
