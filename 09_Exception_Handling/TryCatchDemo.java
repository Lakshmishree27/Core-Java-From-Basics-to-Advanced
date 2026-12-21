/*
 * Topic       : Exception Handling
 * Program     : TryCatchDemo.java
 * Objective   : Demonstrate basic try-catch exception handling by catching an
 *               ArithmeticException during division by zero so the program
 *               continues running normally.
 * Compile     : javac TryCatchDemo.java
 * Run         : java TryCatchDemo
 * Sample Output:
 * === Try-Catch Demo ===
 * Attempting to divide 100 by 0...
 * Exception caught: / by zero
 * Tip: Always check that the divisor is not zero before dividing.
 * Program completed normally without crashing.
 */

public class TryCatchDemo {

    public static void main(String[] args) {
        System.out.println("=== Try-Catch Demo ===");

        int numerator = 100;
        int denominator = 0;

        System.out.println("Attempting to divide " + numerator + " by " + denominator + "...");

        try {
            // Code that may throw an exception goes inside the try block
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            // This block runs only if an ArithmeticException occurs
            System.out.println("Exception caught: " + e.getMessage());
            System.out.println("Tip: Always check that the divisor is not zero before dividing.");
        }

        // Execution continues normally after the exception is handled
        System.out.println("Program completed normally without crashing.");
    }
}
