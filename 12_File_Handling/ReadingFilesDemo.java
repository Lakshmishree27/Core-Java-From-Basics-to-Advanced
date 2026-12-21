/*
 * Topic       : File Handling
 * Program     : Reading Files
 * Objective   : Demonstrate reading text files using both java.util.Scanner and
 *               java.nio.file.Files.readAllLines(). Automatically creates a sample
 *               file if it does not exist so the program runs standalone.
 *
 * Compile     : javac ReadingFilesDemo.java
 * Run         : java ReadingFilesDemo
 *
 * Sample Output:
 * Sample input file prepared: reading_sample.txt
 *
 * --- Reading with Scanner ---
 * Line 1: Hello from Core Java File Handling!
 * Line 2: Reading files with Scanner is beginner-friendly.
 * Line 3: Files.readAllLines() loads all lines into a List.
 *
 * --- Reading with Files.readAllLines() ---
 * Total lines read: 3
 * > Hello from Core Java File Handling!
 * > Reading files with Scanner is beginner-friendly.
 * > Files.readAllLines() loads all lines into a List.
 */

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ReadingFilesDemo {
    public static void main(String[] args) {
        Path filePath = Paths.get("reading_sample.txt");

        try {
            // Ensure a sample file exists so this program always runs standalone
            if (!Files.exists(filePath)) {
                List<String> starterLines = Arrays.asList(
                    "Hello from Core Java File Handling!",
                    "Reading files with Scanner is beginner-friendly.",
                    "Files.readAllLines() loads all lines into a List."
                );
                Files.write(filePath, starterLines, StandardCharsets.UTF_8);
                System.out.println("Sample input file prepared: " + filePath.getFileName());
            }

            // Approach 1: Read line by line using Scanner (try-with-resources auto-closes it)
            System.out.println("\n--- Reading with Scanner ---");
            try (Scanner scanner = new Scanner(filePath, StandardCharsets.UTF_8.name())) {
                int lineNumber = 1;
                while (scanner.hasNextLine()) {
                    System.out.println("Line " + lineNumber + ": " + scanner.nextLine());
                    lineNumber++;
                }
            }

            // Approach 2: Read all lines at once using NIO Files.readAllLines()
            System.out.println("\n--- Reading with Files.readAllLines() ---");
            List<String> allLines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            System.out.println("Total lines read: " + allLines.size());
            for (String line : allLines) {
                System.out.println("> " + line);
            }

        } catch (IOException e) {
            System.out.println("Error handling file: " + e.getMessage());
        }
    }
}
