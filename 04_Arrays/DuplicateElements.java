/*
 * Topic         : 04_Arrays
 * Program       : DuplicateElements.java
 * Objective     : Identify and print unique duplicate elements in an integer array without repeating them.
 * Compile       : javac DuplicateElements.java
 * Run           : java DuplicateElements
 * Sample Output :
 * Array              : [4, 2, 7, 2, 8, 4, 9, 4]
 * Duplicate Elements : 4 2
 */

import java.util.Arrays;

public class DuplicateElements {

    public static void main(String[] args) {
        int[] numbers = {4, 2, 7, 2, 8, 4, 9, 4};

        // Track indices already matched as duplicates so each duplicate prints once.
        boolean[] visited = new boolean[numbers.length];
        boolean foundAny = false;

        System.out.println("Array              : " + Arrays.toString(numbers));
        System.out.print("Duplicate Elements : ");

        for (int i = 0; i < numbers.length; i++) {
            if (visited[i]) {
                continue;
            }

            boolean isDuplicate = false;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    visited[j] = true;
                    isDuplicate = true;
                }
            }

            if (isDuplicate) {
                if (foundAny) {
                    System.out.print(" ");
                }
                System.out.print(numbers[i]);
                foundAny = true;
            }
        }

        if (!foundAny) {
            System.out.print("None");
        }
        System.out.println();
    }
}
