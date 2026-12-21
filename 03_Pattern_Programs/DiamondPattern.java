/*
 * Topic         : 03_Pattern_Programs
 * Program       : DiamondPattern.java
 * Objective     : Print a full centered star diamond by combining an upper and lower pyramid.
 * Compile       : javac DiamondPattern.java
 * Run           : java DiamondPattern
 * Sample Output :
 *     *
 *    ***
 *   *****
 *  *******
 * *********
 *  *******
 *   *****
 *    ***
 *     *
 */

public class DiamondPattern {

    public static void main(String[] args) {
        int halfRows = 5;

        // Upper half (including the middle widest row)
        for (int i = 1; i <= halfRows; i++) {
            for (int space = 1; space <= halfRows - i; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower half (starts at halfRows - 1 so the middle row is not duplicated)
        for (int i = halfRows - 1; i >= 1; i--) {
            for (int space = 1; space <= halfRows - i; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
