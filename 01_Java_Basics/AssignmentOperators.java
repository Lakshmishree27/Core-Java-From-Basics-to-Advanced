/*
 * Topic         : 01_Java_Basics
 * Program       : AssignmentOperators.java
 * Objective     : Demonstrate simple (=) and compound assignment operators (+=, -=, *=, /=, %=).
 * Compile       : javac AssignmentOperators.java
 * Run           : java AssignmentOperators
 * Sample Output :
 * Initial value (=)   : 20
 * After += 10         : 30
 * After -= 5          : 25
 * After *= 2          : 50
 * After /= 4          : 12
 * After %= 5          : 2
 */

public class AssignmentOperators {

    public static void main(String[] args) {
        // Simple assignment
        int num = 20;
        System.out.println("Initial value (=)   : " + num);

        // Compound assignment operators combine arithmetic with assignment.
        num += 10; // Same as: num = num + 10
        System.out.println("After += 10         : " + num);

        num -= 5;  // Same as: num = num - 5
        System.out.println("After -= 5          : " + num);

        num *= 2;  // Same as: num = num * 2
        System.out.println("After *= 2          : " + num);

        num /= 4;  // Same as: num = num / 4 (integer division: 50 / 4 = 12)
        System.out.println("After /= 4          : " + num);

        num %= 5;  // Same as: num = num % 5 (remainder: 12 % 5 = 2)
        System.out.println("After %= 5          : " + num);
    }
}
