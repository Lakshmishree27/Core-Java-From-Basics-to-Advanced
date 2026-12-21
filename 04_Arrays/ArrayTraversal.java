/*
 * Topic         : 04_Arrays
 * Program       : ArrayTraversal.java
 * Objective     : Traverse an array using a classic for loop, enhanced for-each loop, and reverse loop.
 * Compile       : javac ArrayTraversal.java
 * Run           : java ArrayTraversal
 * Sample Output :
 * === Classic for Loop ===
 * Index 0: 10
 * Index 1: 20
 * Index 2: 30
 * Index 3: 40
 * Index 4: 50
 *
 * === Enhanced for-each Loop ===
 * 10 20 30 40 50
 *
 * === Reverse Traversal ===
 * 50 40 30 20 10
 */

public class ArrayTraversal {

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // 1. Classic for loop: useful when you need the element index.
        System.out.println("=== Classic for Loop ===");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        // 2. Enhanced for-each loop: clean syntax for reading every element forward.
        System.out.println();
        System.out.println("=== Enhanced for-each Loop ===");
        int count = 0;
        for (int value : numbers) {
            System.out.print(value);
            count++;
            if (count < numbers.length) {
                System.out.print(" ");
            }
        }
        System.out.println();

        // 3. Reverse traversal: starts at the last index (length - 1) and decrements to 0.
        System.out.println();
        System.out.println("=== Reverse Traversal ===");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i > 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
