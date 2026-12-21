/*
 * Topic         : 03_Pattern_Programs
 * Program       : PyramidPattern.java
 * Objective     : Print a centered star pyramid using nested loops.
 * Compile       : javac PyramidPattern.java
 * Run           : java PyramidPattern
 * Sample Output :
 *     *
 *    ***
 *   *****
 *  *******
 * *********
 */

public class PyramidPattern {

    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            // Print leading spaces to center the stars.
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }

            // Row i contains (2 * i - 1) stars.
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
