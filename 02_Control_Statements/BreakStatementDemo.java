/*
 * Topic         : 02_Control_Statements
 * Program       : BreakStatementDemo.java
 * Objective     : Demonstrate the break statement to exit a loop early when a condition is met.
 * Compile       : javac BreakStatementDemo.java
 * Run           : java BreakStatementDemo
 * Sample Output :
 * Searching for 6 in range 1 to 10:
 * Checking: 1
 * Checking: 2
 * Checking: 3
 * Checking: 4
 * Checking: 5
 * Checking: 6
 * Found target 6! Exiting loop early.
 * Loop finished.
 */

public class BreakStatementDemo {

    public static void main(String[] args) {
        int target = 6;

        System.out.println("Searching for " + target + " in range 1 to 10:");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Checking: " + i);
            if (i == target) {
                System.out.println("Found target " + target + "! Exiting loop early.");
                break; // Immediately terminates the enclosing for loop
            }
        }

        System.out.println("Loop finished.");
    }
}
