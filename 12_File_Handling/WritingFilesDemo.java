/*
 * Topic       : File Handling
 * Program     : WritingFilesDemo.java
 * Objective   : Demonstrate writing text files using both java.nio.file.Files.write()
 *               and PrintWriter with clean try-with-resources handling.
 * Compile     : javac WritingFilesDemo.java
 * Run         : java WritingFilesDemo
 * Sample Output:
 * === Writing Files Demo ===
 * Wrote 3 lines using Files.write() to sample_nio_output.txt
 * Wrote formatted report using PrintWriter to sample_printwriter_output.txt
 * --- Contents of sample_printwriter_output.txt ---
 * Student: Aarav | Score: 92 | Grade: A
 * Student: Meera | Score: 87 | Grade: A
 * Report complete.
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class WritingFilesDemo {

    public static void main(String[] args) {
        System.out.println("=== Writing Files Demo ===");

        Path nioFile = Paths.get("sample_nio_output.txt");
        Path reportFile = Paths.get("sample_printwriter_output.txt");

        try {
            // 1. Writing multiple lines quickly with Files.write()
            List<String> lines = Arrays.asList(
                "Core Java Training Notes",
                "Written using java.nio.file.Files.write()",
                "UTF-8 encoding preserved."
            );
            Files.write(nioFile, lines, StandardCharsets.UTF_8);
            System.out.println("Wrote " + lines.size() + " lines using Files.write() to " + nioFile.getFileName());

            // 2. Writing formatted output with PrintWriter
            try (PrintWriter writer = new PrintWriter(reportFile.toFile(), "UTF-8")) {
                writer.printf("Student: %s | Score: %d | Grade: %s%n", "Aarav", 92, "A");
                writer.printf("Student: %s | Score: %d | Grade: %s%n", "Meera", 87, "A");
                writer.println("Report complete.");
            }
            System.out.println("Wrote formatted report using PrintWriter to " + reportFile.getFileName());

            // Read back reportFile to verify
            System.out.println("--- Contents of " + reportFile.getFileName() + " ---");
            List<String> reportLines = Files.readAllLines(reportFile, StandardCharsets.UTF_8);
            for (String line : reportLines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
