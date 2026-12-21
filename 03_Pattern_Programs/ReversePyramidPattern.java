/*
 * Topic         : 03_Pattern_Programs
 * Program       : ReversePyramidPattern.java
 * Objective     : Print an inverted (reverse) centered star pyramid using nested loops.
 * Compile       : javac ReversePyramidPattern.java
 * Run           : java ReversePyramidPattern
 * Sample Output :
 * *********
 *  *******
 *   *****
 *    ***
 *     *
 */

public class ReversePyramidPattern {

    public static void main(String[] args) {
        int rows = 5;

        for (int i = rows; i >= 1; i--) {
            // Print leading spaces increasing with each row down.
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }

            // Print decreasing odd number of stars: 9, 7, 5, 3, 1.
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
