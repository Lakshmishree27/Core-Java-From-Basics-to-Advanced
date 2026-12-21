/*
 * Topic         : Strings
 * Program       : CharacterCounting.java
 * Objective     : Count vowels, consonants, digits, spaces, special characters,
 *                 and the frequency of a target character in a String.
 * Compile       : javac CharacterCounting.java
 * Run           : java CharacterCounting
 * Sample Input  :
 * Hello Java 123!
 * a
 * Sample Output :
 * Enter a string: Hello Java 123!
 * Enter target character to count: a
 * --- Character Breakdown ---
 * Vowels             : 4
 * Consonants         : 5
 * Digits             : 3
 * Spaces             : 2
 * Special Characters : 1
 * Frequency of 'a'   : 2
 */

import java.util.Scanner;

public class CharacterCounting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        System.out.print("Enter target character to count: ");
        String targetInput = scanner.nextLine();
        char target = targetInput.isEmpty() ? ' ' : Character.toLowerCase(targetInput.charAt(0));

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int specialChars = 0;
        int targetCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            char lower = Character.toLowerCase(ch);

            // Count frequency of target character (case-insensitive)
            if (lower == target) {
                targetCount++;
            }

            // Classify character into its category
            if (lower >= 'a' && lower <= 'z') {
                if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (ch == ' ') {
                spaces++;
            } else {
                specialChars++;
            }
        }

        System.out.println("--- Character Breakdown ---");
        System.out.println("Vowels             : " + vowels);
        System.out.println("Consonants         : " + consonants);
        System.out.println("Digits             : " + digits);
        System.out.println("Spaces             : " + spaces);
        System.out.println("Special Characters : " + specialChars);
        System.out.println("Frequency of '" + target + "'   : " + targetCount);

        scanner.close();
    }
}
