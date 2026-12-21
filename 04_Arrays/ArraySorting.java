/*
 * Topic         : 04_Arrays
 * Program       : ArraySorting.java
 * Objective     : Sort an integer array using manual bubble sort and Java's built-in Arrays.sort method.
 * Compile       : javac ArraySorting.java
 * Run           : java ArraySorting
 * Sample Output :
 * Original Array      : [64, 34, 25, 12, 22, 11, 90]
 * After Bubble Sort   : [11, 12, 22, 25, 34, 64, 90]
 * After Arrays.sort() : [11, 12, 22, 25, 34, 64, 90]
 */

import java.util.Arrays;

public class ArraySorting {

    // Manual Bubble Sort: repeatedly swaps adjacent elements that are out of order.
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // Stop early if the array is already sorted on this pass.
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90};

        // Copy the original array so both sorting approaches start from the same data.
        int[] bubbleSorted = Arrays.copyOf(original, original.length);
        int[] builtInSorted = Arrays.copyOf(original, original.length);

        bubbleSort(bubbleSorted);
        Arrays.sort(builtInSorted);

        System.out.println("Original Array      : " + Arrays.toString(original));
        System.out.println("After Bubble Sort   : " + Arrays.toString(bubbleSorted));
        System.out.println("After Arrays.sort() : " + Arrays.toString(builtInSorted));
    }
}
