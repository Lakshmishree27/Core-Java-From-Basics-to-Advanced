/*
 * Topic       : File Handling
 * Program     : BufferedReaderDemo.java
 * Objective   : Demonstrate efficient line-by-line file reading using
 *               BufferedReader wrapping a FileReader. Auto-creates the sample
 *               file if missing so the program runs standalone.
 * Compile     : javac BufferedReaderDemo.java
 * Run         : java BufferedReaderDemo
 * Sample Output:
 * === BufferedReader Demo ===
 * 1: BufferedReader buffers characters for fast reading.
 * 2: readLine() returns one line at a time without newline characters.
 * 3: It returns null when the end of file is reached.
 * Total lines read: 3
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedReaderDemo {

    private static final String FILE_NAME = "sample_buffered_read.txt";

    // Create sample input file automatically if absent
    private static void ensureSampleFileExists() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("BufferedReader buffers characters for fast reading.");
                writer.newLine();
                writer.write("readLine() returns one line at a time without newline characters.");
                writer.newLine();
                writer.write("It returns null when the end of file is reached.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== BufferedReader Demo ===");

        try {
            ensureSampleFileExists();

            int lineCount = 0;

            // BufferedReader wraps FileReader to read chunks efficiently
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lineCount++;
                    System.out.println(lineCount + ": " + line);
                }
            }

            System.out.println("Total lines read: " + lineCount);
        } catch (IOException e) {
            System.out.println("Error reading file with BufferedReader: " + e.getMessage());
        }
    }
}
