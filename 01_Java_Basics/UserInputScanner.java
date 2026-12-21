/*
 * Topic         : 01_Java_Basics
 * Program       : UserInputScanner.java
 * Objective     : Read String, int, double, char, and boolean inputs from the user using Scanner.
 * Compile       : javac UserInputScanner.java
 * Run           : java UserInputScanner
 * Sample Input  :
 * Priya Sharma
 * 21
 * 88.5
 * A
 * true
 * Sample Output :
 * Enter your full name: Priya Sharma
 * Enter your age (int): 21
 * Enter your score (double): 88.5
 * Enter your grade (char): A
 * Are you enrolled? (true/false): true
 *
 * === User Details ===
 * Name     : Priya Sharma
 * Age      : 21
 * Score    : 88.5
 * Grade    : A
 * Enrolled : true
 */

import java.util.Scanner;

public class UserInputScanner {

    public static void main(String[] args) {
        // Create a Scanner object to read input from System.in (keyboard).
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String name = scanner.nextLine(); // Reads an entire line including spaces

        System.out.print("Enter your age (int): ");
        int age = scanner.nextInt();

        System.out.print("Enter your score (double): ");
        double score = scanner.nextDouble();

        System.out.print("Enter your grade (char): ");
        char grade = scanner.next().charAt(0); // Reads a word and takes its first character

        System.out.print("Are you enrolled? (true/false): ");
        boolean isEnrolled = scanner.nextBoolean();

        System.out.println();
        System.out.println("=== User Details ===");
        System.out.println("Name     : " + name);
        System.out.println("Age      : " + age);
        System.out.println("Score    : " + score);
        System.out.println("Grade    : " + grade);
        System.out.println("Enrolled : " + isEnrolled);

        // Always close Scanner to release the underlying input stream.
        scanner.close();
    }
}
