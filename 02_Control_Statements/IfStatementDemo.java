/*
 * Topic       : Control Statements
 * Program     : If Statement
 * Objective   : Demonstrate the simple if statement to execute a block of code
 *               only when a specified boolean condition evaluates to true.
 *
 * Compile     : javac IfStatementDemo.java
 * Run         : java IfStatementDemo
 *
 * Sample Input:
 * Enter your age: 20
 * Enter your exam score (0-100): 88
 *
 * Sample Output:
 * You are eligible to vote.
 * Excellent performance! You passed with distinction.
 * Program check completed.
 */

import java.util.Scanner;

public class IfStatementDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Example 1: Checking voting eligibility
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // The code inside the if block runs only when age >= 18 is true
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        }

        // Example 2: Checking distinction score
        System.out.print("Enter your exam score (0-100): ");
        int score = scanner.nextInt();

        if (score >= 75) {
            System.out.println("Excellent performance! You passed with distinction.");
        }

        // This statement always executes regardless of the if conditions above
        System.out.println("Program check completed.");

        // Always close the Scanner when done reading input
        scanner.close();
    }
}
