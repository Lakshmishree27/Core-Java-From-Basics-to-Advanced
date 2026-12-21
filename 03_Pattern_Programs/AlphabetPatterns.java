/*
 * Topic         : 03_Pattern_Programs
 * Program       : AlphabetPatterns.java
 * Objective     : Print an alphabet right triangle (A, AB, ABC...) and a centered alphabet pyramid.
 * Compile       : javac AlphabetPatterns.java
 * Run           : java AlphabetPatterns
 * Sample Output :
 * === Alphabet Triangle ===
 * A
 * AB
 * ABC
 * ABCD
 * ABCDE
 *
 * === Centered Alphabet Pyramid ===
 *     A
 *    ABA
 *   ABCBA
 *  ABCDCBA
 * ABCDEDCBA
 */

public class AlphabetPatterns {

    public static void main(String[] args) {
        int rows = 5;

        // Pattern 1: Alphabet Right Triangle
        System.out.println("=== Alphabet Triangle ===");
        for (int i = 1; i <= rows; i++) {
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }

        // Pattern 2: Centered Palindromic Alphabet Pyramid
        System.out.println();
        System.out.println("=== Centered Alphabet Pyramid ===");
        for (int i = 1; i <= rows; i++) {
            // Print leading spaces to center the pyramid.
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }

            // Ascending letters: A up to the peak letter of the row.
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }

            // Descending letters: step back two characters from ch after the loop.
            ch -= 2;
            for (int j = 1; j < i; j++) {
                System.out.print(ch);
                ch--;
            }

            System.out.println();
        }
    }
}
