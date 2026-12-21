/*
 * Topic         : 01_Java_Basics
 * Program       : LogicalOperators.java
 * Objective     : Demonstrate logical AND (&&), OR (||), and NOT (!) with truth-table examples.
 * Compile       : javac LogicalOperators.java
 * Run           : java LogicalOperators
 * Sample Output :
 * === Truth Examples ===
 * true && true   = true
 * true && false  = false
 * true || false  = true
 * false || false = false
 * !true          = false
 * !false         = true
 *
 * === Practical Example ===
 * Eligible to drive (age >= 18 && hasLicense): true
 * Needs assistance (isStudent || isSenior)    : true
 * Not suspended (!isSuspended)                : true
 */

public class LogicalOperators {

    public static void main(String[] args) {
        // Basic truth-table demonstrations
        System.out.println("=== Truth Examples ===");
        System.out.println("true && true   = " + (true && true));
        System.out.println("true && false  = " + (true && false));
        System.out.println("true || false  = " + (true || false));
        System.out.println("false || false = " + (false || false));
        System.out.println("!true          = " + (!true));
        System.out.println("!false         = " + (!false));

        // Practical condition checks
        int age = 22;
        boolean hasLicense = true;
        boolean isStudent = true;
        boolean isSenior = false;
        boolean isSuspended = false;

        System.out.println();
        System.out.println("=== Practical Example ===");
        System.out.println("Eligible to drive (age >= 18 && hasLicense): " + (age >= 18 && hasLicense));
        System.out.println("Needs assistance (isStudent || isSenior)    : " + (isStudent || isSenior));
        System.out.println("Not suspended (!isSuspended)                : " + (!isSuspended));
    }
}
