/*
 * Topic         : Strings
 * Program       : ReverseString.java
 * Objective     : Reverse a user-provided String using a loop and using StringBuilder.
 * Compile       : javac ReverseString.java
 * Run           : java ReverseString
 * Sample Input  :
 * Core Java
 * Sample Output :
 * Enter a string: Core Java
 * Original String           : Core Java
 * Reversed (using loop)     : avaJ eroC
 * Reversed (StringBuilder)  : avaJ eroC
 */

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Method 1: Manual reversal using a backward for-loop and StringBuilder
        StringBuilder manualReversed = new StringBuilder();
        for (int i = input.length() - 1; i >= 0; i--) {
            manualReversed.append(input.charAt(i));
        }

        // Method 2: Built-in StringBuilder reverse() method
        String builtInReversed = new StringBuilder(input).reverse().toString();

        System.out.println("Original String           : " + input);
        System.out.println("Reversed (using loop)     : " + manualReversed.toString());
        System.out.println("Reversed (StringBuilder)  : " + builtInReversed);

        scanner.close();
    }
}
