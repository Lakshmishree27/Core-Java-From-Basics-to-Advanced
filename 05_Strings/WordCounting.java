/*
 * Topic         : Strings
 * Program       : WordCounting.java
 * Objective     : Count total words in a sentence and display the frequency of each word.
 * Compile       : javac WordCounting.java
 * Run           : java WordCounting
 * Sample Input  :
 * Java is fun and Java is powerful
 * Sample Output :
 * Enter a sentence: Java is fun and Java is powerful
 * Total words: 7
 * Word Frequencies:
 * java     : 2
 * is       : 2
 * fun      : 1
 * and      : 1
 * powerful : 1
 */

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class WordCounting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Total words: 0");
            scanner.close();
            return;
        }

        // Split on one or more whitespace characters using regex "\\s+"
        String[] words = sentence.split("\\s+");
        System.out.println("Total words: " + words.length);

        // LinkedHashMap preserves the order in which words first appear
        Map<String, Integer> frequencies = new LinkedHashMap<String, Integer>();
        for (String word : words) {
            // Convert to lowercase and strip basic surrounding punctuation
            String normalized = word.toLowerCase().replaceAll("[^a-z0-9]", "");
            if (!normalized.isEmpty()) {
                int currentCount = frequencies.containsKey(normalized) ? frequencies.get(normalized) : 0;
                frequencies.put(normalized, currentCount + 1);
            }
        }

        System.out.println("Word Frequencies:");
        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            System.out.printf("%-8s : %d%n", entry.getKey(), entry.getValue());
        }

        scanner.close();
    }
}
