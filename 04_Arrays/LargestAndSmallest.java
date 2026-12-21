/*
 * Topic         : 04_Arrays
 * Program       : LargestAndSmallest.java
 * Objective     : Find the largest and smallest elements in an array in a single pass.
 * Compile       : javac LargestAndSmallest.java
 * Run           : java LargestAndSmallest
 * Sample Output :
 * Array    : [45, 12, 89, 3, 67, 28, 94, 19]
 * Smallest : 3
 * Largest  : 94
 */

import java.util.Arrays;

public class LargestAndSmallest {

    public static void main(String[] args) {
        int[] numbers = {45, 12, 89, 3, 67, 28, 94, 19};

        // Assume the first element is both smallest and largest initially.
        int smallest = numbers[0];
        int largest = numbers[0];

        // Compare every remaining element against the current min and max.
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Array    : " + Arrays.toString(numbers));
        System.out.println("Smallest : " + smallest);
        System.out.println("Largest  : " + largest);
    }
}
