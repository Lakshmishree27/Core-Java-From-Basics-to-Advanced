/*
 * Topic       : Exception Handling
 * Program     : Nested Try Block
 * Objective   : Demonstrate nesting one try-catch block inside another to handle
 *               different errors at inner and outer levels independently.
 *
 * Compile     : javac NestedTryDemo.java
 * Run         : java NestedTryDemo
 *
 * Sample Output:
 * Outer try block started.
 * Inner try 1: Division by zero caught inside inner block -> / by zero
 * Inner try 2: Array index error caught inside inner block -> 5
 * Outer try continues safely after handling inner exceptions.
 * Program completed normally.
 */

public class NestedTryDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try block started.");

            // Inner try block 1: handles arithmetic errors locally
            try {
                int result = 50 / 0; // Throws ArithmeticException
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Inner try 1: Division by zero caught inside inner block -> " + e.getMessage());
            }

            // Inner try block 2: handles array index errors locally
            try {
                int[] numbers = {10, 20, 30};
                System.out.println(numbers[5]); // Throws ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner try 2: Array index error caught inside inner block -> " + e.getMessage());
            }

            // Because both inner exceptions were handled, the outer try continues
            System.out.println("Outer try continues safely after handling inner exceptions.");

        } catch (Exception e) {
            // Acts as a safety net for any exception not handled by inner blocks
            System.out.println("Outer catch handled unexpected exception: " + e.getMessage());
        }

        System.out.println("Program completed normally.");
    }
}
