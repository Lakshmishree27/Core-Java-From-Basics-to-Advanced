/*
 * Topic         : Strings
 * Program       : PalindromeString.java
 * Objective     : Check whether a given String is a palindrome (ignoring case and spaces).
 * Compile       : javac PalindromeString.java
 * Run           : java PalindromeString
 * Sample Input  :
 * Madam
 * Sample Output :
 * Enter a string: Madam
 * Cleaned string: madam
 * Result: "Madam" is a palindrome.
 */

import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String original = scanner.nextLine();

        // Normalize by removing spaces and converting to lowercase
        String cleaned = original.replace(" ", "").toLowerCase();

        // Two-pointer technique to compare characters from both ends
        boolean isPalindrome = true;
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Cleaned string: " + cleaned);
        if (isPalindrome) {
            System.out.println("Result: \"" + original + "\" is a palindrome.");
        } else {
            System.out.println("Result: \"" + original + "\" is NOT a palindrome.");
        }

        scanner.close();
    }
}
