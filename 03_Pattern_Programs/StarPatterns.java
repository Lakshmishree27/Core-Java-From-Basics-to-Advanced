/*
 * Topic         : 03_Pattern_Programs
 * Program       : StarPatterns.java
 * Objective     : Print a right triangle, inverted right triangle, and hollow square star pattern.
 * Compile       : javac StarPatterns.java
 * Run           : java StarPatterns
 * Sample Output :
 * === Right Triangle ===
 * *
 * **
 * ***
 * ****
 * *****
 *
 * === Inverted Right Triangle ===
 * *****
 * ****
 * ***
 * **
 * *
 *
 * === Hollow Square ===
 * *****
 * *   *
 * *   *
 * *   *
 * *****
 */

public class StarPatterns {

    public static void main(String[] args) {
        int rows = 5;

        // Pattern 1: Right Triangle
        System.out.println("=== Right Triangle ===");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Pattern 2: Inverted Right Triangle
        System.out.println();
        System.out.println("=== Inverted Right Triangle ===");
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Pattern 3: Hollow Square
        System.out.println();
        System.out.println("=== Hollow Square ===");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                // Print '*' only on the first/last row or first/last column.
                if (i == 1 || i == rows || j == 1 || j == rows) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
