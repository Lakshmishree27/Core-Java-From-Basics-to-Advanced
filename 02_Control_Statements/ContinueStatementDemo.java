/*
 * Topic         : 02_Control_Statements
 * Program       : ContinueStatementDemo.java
 * Objective     : Demonstrate the continue statement to skip the current loop iteration.
 * Compile       : javac ContinueStatementDemo.java
 * Run           : java ContinueStatementDemo
 * Sample Output :
 * Odd numbers from 1 to 10 (even numbers skipped):
 * 1 3 5 7 9
 *
 * Numbers 1 to 6 excluding 4:
 * 1 2 3 5 6
 */

public class ContinueStatementDemo {

    public static void main(String[] args) {
        System.out.println("Odd numbers from 1 to 10 (even numbers skipped):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // Skips the print statement for even numbers
            }
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("Numbers 1 to 6 excluding 4:");
        for (int i = 1; i <= 6; i++) {
            if (i == 4) {
                continue; // Skips printing 4 and jumps to i = 5
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
