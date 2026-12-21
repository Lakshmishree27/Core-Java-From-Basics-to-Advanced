/*
 * Topic         : 02_Control_Statements
 * Program       : ElseIfLadderDemo.java
 * Objective     : Use an else-if ladder to assign a letter grade based on numeric marks.
 * Compile       : javac ElseIfLadderDemo.java
 * Run           : java ElseIfLadderDemo
 * Sample Input  :
 * 82
 * Sample Output :
 * Enter marks (0-100): 82
 * Grade: A
 */

import java.util.Scanner;

public class ElseIfLadderDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter marks (0-100): ");
        int marks = scanner.nextInt();

        // Conditions are evaluated top to bottom; the first matching branch executes.
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Please enter a value between 0 and 100.");
        } else if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 80) {
            System.out.println("Grade: A");
        } else if (marks >= 70) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F (Fail)");
        }

        scanner.close();
    }
}
