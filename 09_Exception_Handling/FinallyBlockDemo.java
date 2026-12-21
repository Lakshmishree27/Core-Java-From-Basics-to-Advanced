/*
 * Topic       : Exception Handling
 * Program     : FinallyBlockDemo.java
 * Objective   : Demonstrate that the finally block always executes whether an
 *               exception occurs or not, making it ideal for cleanup tasks.
 * Compile     : javac FinallyBlockDemo.java
 * Run         : java FinallyBlockDemo
 * Sample Output:
 * === Finally Block Demo ===
 * --- Test 1: No Exception ---
 * Result of 20 / 4 = 5
 * Finally block executed (cleanup complete).
 * --- Test 2: With Exception ---
 * Caught ArithmeticException: / by zero
 * Finally block executed (cleanup complete).
 * End of program.
 */

public class FinallyBlockDemo {

    public static void divideAndCleanup(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result of " + a + " / " + b + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            // Runs in ALL cases: success or exception
            System.out.println("Finally block executed (cleanup complete).");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Finally Block Demo ===");

        System.out.println("--- Test 1: No Exception ---");
        divideAndCleanup(20, 4);

        System.out.println("--- Test 2: With Exception ---");
        divideAndCleanup(20, 0);

        System.out.println("End of program.");
    }
}
