/*
 * Topic         : 04_Arrays
 * Program       : ArraySearching.java
 * Objective     : Demonstrate linear search on an unsorted array and binary search on a sorted array.
 * Compile       : javac ArraySearching.java
 * Run           : java ArraySearching
 * Sample Output :
 * Unsorted Array : [15, 42, 7, 23, 89, 31, 56]
 * Linear Search for 23 -> Found at index 3
 *
 * Sorted Array   : [7, 15, 23, 31, 42, 56, 89]
 * Binary Search for 42 -> Found at index 4
 * Binary Search for 99 -> Not found
 */

import java.util.Arrays;

public class ArraySearching {

    // Linear search checks elements one by one (works on unsorted arrays).
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1; // -1 indicates target was not found
    }

    // Binary search repeatedly halves the search space (requires a sorted array).
    public static int binarySearch(int[] sortedArr, int target) {
        int low = 0;
        int high = sortedArr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // Avoids potential integer overflow

            if (sortedArr[mid] == target) {
                return mid;
            } else if (sortedArr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {15, 42, 7, 23, 89, 31, 56};
        System.out.println("Unsorted Array : " + Arrays.toString(data));

        int linearTarget = 23;
        int linearIndex = linearSearch(data, linearTarget);
        System.out.println("Linear Search for " + linearTarget + " -> "
                + (linearIndex != -1 ? "Found at index " + linearIndex : "Not found"));

        // Sort a copy before performing binary search.
        int[] sortedData = Arrays.copyOf(data, data.length);
        Arrays.sort(sortedData);

        System.out.println();
        System.out.println("Sorted Array   : " + Arrays.toString(sortedData));

        int binaryTarget1 = 42;
        int binaryIndex1 = binarySearch(sortedData, binaryTarget1);
        System.out.println("Binary Search for " + binaryTarget1 + " -> "
                + (binaryIndex1 != -1 ? "Found at index " + binaryIndex1 : "Not found"));

        int binaryTarget2 = 99;
        int binaryIndex2 = binarySearch(sortedData, binaryTarget2);
        System.out.println("Binary Search for " + binaryTarget2 + " -> "
                + (binaryIndex2 != -1 ? "Found at index " + binaryIndex2 : "Not found"));
    }
}
