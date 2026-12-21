/*
 * Topic         : 01_Java_Basics
 * Program       : OperatorsOverview.java
 * Objective     : Provide a concise overview of unary, binary, and ternary operators in Java.
 * Compile       : javac OperatorsOverview.java
 * Run           : java OperatorsOverview
 * Sample Output :
 * === Unary Operators ===
 * Original a       : 5
 * Unary minus (-a) : -5
 * Logical NOT (!b) : false
 *
 * === Binary Operators ===
 * a + c (10 + 4)   : 14
 * a > c (10 > 4)   : true
 *
 * === Ternary Operator ===
 * Larger of 10 and 4 : 10
 */

public class OperatorsOverview {

    public static void main(String[] args) {
        // Unary operators work on a single operand.
        int a = 5;
        boolean flag = true;

        System.out.println("=== Unary Operators ===");
        System.out.println("Original a       : " + a);
        System.out.println("Unary minus (-a) : " + (-a));
        System.out.println("Logical NOT (!b) : " + (!flag));

        // Binary operators work on two operands (e.g., arithmetic, relational, logical).
        a = 10;
        int c = 4;

        System.out.println();
        System.out.println("=== Binary Operators ===");
        System.out.println("a + c (10 + 4)   : " + (a + c));
        System.out.println("a > c (10 > 4)   : " + (a > c));

        // Ternary operator (condition ? valueIfTrue : valueIfFalse) works on three operands.
        int max = (a > c) ? a : c;

        System.out.println();
        System.out.println("=== Ternary Operator ===");
        System.out.println("Larger of " + a + " and " + c + " : " + max);
    }
}
