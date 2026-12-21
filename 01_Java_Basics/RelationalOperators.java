/*
 * Topic         : 01_Java_Basics
 * Program       : RelationalOperators.java
 * Objective     : Demonstrate all six relational (comparison) operators returning boolean values.
 * Compile       : javac RelationalOperators.java
 * Run           : java RelationalOperators
 * Sample Output :
 * Values: a = 10, b = 20
 * a == b : false
 * a != b : true
 * a > b  : false
 * a < b  : true
 * a >= b : false
 * a <= b : true
 */

public class RelationalOperators {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Values: a = " + a + ", b = " + b);

        // Relational operators compare two values and evaluate to true or false.
        System.out.println("a == b : " + (a == b)); // Equal to
        System.out.println("a != b : " + (a != b)); // Not equal to
        System.out.println("a > b  : " + (a > b));  // Greater than
        System.out.println("a < b  : " + (a < b));  // Less than
        System.out.println("a >= b : " + (a >= b)); // Greater than or equal to
        System.out.println("a <= b : " + (a <= b)); // Less than or equal to
    }
}
