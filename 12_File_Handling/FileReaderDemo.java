/*
 * Topic       : File Handling
 * Program     : FileReaderDemo.java
 * Objective   : Demonstrate reading a text file character-by-character using
 *               FileReader and try-with-resources. Automatically creates the
 *               sample file if missing so it runs standalone.
 * Compile     : javac FileReaderDemo.java
 * Run         : java FileReaderDemo
 * Sample Output:
 * === FileReader Demo ===
 * Contents read character-by-character:
 * Hello from FileReader!
 * Each character is read as an int until -1 (EOF).
 * Total characters read: 71
 */

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderDemo {

    private static final String FILE_NAME = "sample_filereader.txt";

    // Creates the input file automatically if it does not exist
    private static void ensureSampleFileExists() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Hello from FileReader!\nEach character is read as an int until -1 (EOF).");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== FileReader Demo ===");

        try {
            ensureSampleFileExists();

            System.out.println("Contents read character-by-character:");
            int charCount = 0;

            // try-with-resources closes FileReader automatically
            try (FileReader reader = new FileReader(FILE_NAME)) {
                int ch;
                // read() returns character code (0..65535), or -1 at end of file
                while ((ch = reader.read()) != -1) {
                    System.out.print((char) ch);
                    charCount++;
                }
            }

            System.out.println();
            System.out.println("Total characters read: " + charCount);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
