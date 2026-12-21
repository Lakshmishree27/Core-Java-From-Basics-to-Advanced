/*
 * Topic         : 01_Java_Basics
 * Program       : ArithmeticOperators.java
 * Objective     : Demonstrate +, -, *, /, and % operators with both int and double values.
 * Compile       : javac ArithmeticOperators.java
 * Run           : java ArithmeticOperators
 * Sample Output :
 * === Integer Arithmetic (a = 17, b = 5) ===
 * a + b = 22
 * a - b = 12
 * a * b = 85
 * a / b = 3
 * a % b = 2
 *
 * === Double Arithmetic (x = 17.0, y = 5.0) ===
 * x + y = 22.0
 * x - y = 12.0
 * x * y = 85.0
 * x / y = 3.4
 * x % y = 2.0
 */

public class ArithmeticOperators {

    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        // Integer division discards the fractional part (17 / 5 = 3).
        System.out.println("=== Integer Arithmetic (a = " + a + ", b = " + b + ") ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b)); // Remainder after division

        double x = 17.0;
        double y = 5.0;

        // Floating-point division retains the fractional part (17.0 / 5.0 = 3.4).
        System.out.println();
        System.out.println("=== Double Arithmetic (x = " + x + ", y = " + y + ") ===");
        System.out.println("x + y = " + (x + y));
        System.out.println("x - y = " + (x - y));
        System.out.println("x * y = " + (x * y));
        System.out.println("x / y = " + (x / y));
        System.out.println("x % y = " + (x % y));
    }
}
