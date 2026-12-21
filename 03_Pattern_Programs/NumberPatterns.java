/*
 * Topic         : 03_Pattern_Programs
 * Program       : NumberPatterns.java
 * Objective     : Print an incremental number triangle, Floyd's triangle, and repeated row numbers.
 * Compile       : javac NumberPatterns.java
 * Run           : java NumberPatterns
 * Sample Output :
 * === Incremental Number Triangle ===
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 * 1 2 3 4 5
 *
 * === Floyd's Triangle ===
 * 1
 * 2 3
 * 4 5 6
 * 7 8 9 10
 *
 * === Repeated Row Numbers ===
 * 1
 * 2 2
 * 3 3 3
 * 4 4 4 4
 * 5 5 5 5 5
 */

public class NumberPatterns {

    public static void main(String[] args) {
        int rows = 5;

        // Pattern 1: Incremental Number Triangle
        System.out.println("=== Incremental Number Triangle ===");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                if (j < i) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Pattern 2: Floyd's Triangle (continuous increasing numbers)
        System.out.println();
        System.out.println("=== Floyd's Triangle ===");
        int floydRows = 4;
        int currentNumber = 1;
        for (int i = 1; i <= floydRows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(currentNumber);
                if (j < i) {
                    System.out.print(" ");
                }
                currentNumber++;
            }
            System.out.println();
        }

        // Pattern 3: Repeated Row Numbers
        System.out.println();
        System.out.println("=== Repeated Row Numbers ===");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                if (j < i) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
