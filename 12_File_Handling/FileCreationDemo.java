/*
 * Topic       : File Handling
 * Program     : File Creation
 * Objective   : Demonstrate creating a new file using java.io.File and inspecting
 *               basic file metadata such as existence, permissions, and size.
 *
 * Compile     : javac FileCreationDemo.java
 * Run         : java FileCreationDemo
 *
 * Sample Output:
 * File created successfully: sample_created_file.txt
 * File Name     : sample_created_file.txt
 * Absolute Path : C:\...\sample_created_file.txt
 * Exists        : true
 * Is File       : true
 * Can Read      : true
 * Can Write     : true
 * Size (bytes)  : 0
 */

import java.io.File;
import java.io.IOException;

public class FileCreationDemo {
    public static void main(String[] args) {
        // Specify a relative file name in the current working directory
        File file = new File("sample_created_file.txt");

        try {
            // createNewFile() returns true if created, false if it already existed
            if (file.createNewFile()) {
                System.out.println("File created successfully: " + file.getName());
            } else {
                System.out.println("File already exists: " + file.getName());
            }

            // Inspect useful metadata about the file
            System.out.println("File Name     : " + file.getName());
            System.out.println("Absolute Path : " + file.getAbsolutePath());
            System.out.println("Exists        : " + file.exists());
            System.out.println("Is File       : " + file.isFile());
            System.out.println("Can Read      : " + file.canRead());
            System.out.println("Can Write     : " + file.canWrite());
            System.out.println("Size (bytes)  : " + file.length());

        } catch (IOException e) {
            System.out.println("An error occurred while creating the file: " + e.getMessage());
        }
    }
}
