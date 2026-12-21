/*
 * Topic         : 04_Arrays
 * Program       : OneDimensionalArray.java
 * Objective     : Demonstrate declaring, initializing, modifying, and computing the sum/average of a 1D array.
 * Compile       : javac OneDimensionalArray.java
 * Run           : java OneDimensionalArray
 * Sample Output :
 * Array Length     : 5
 * First Element    : 85
 * Updated Element  : marks[2] = 95
 * All Elements     : 85 90 95 88 92
 * Total Marks      : 450
 * Average Marks    : 90.0
 */

public class OneDimensionalArray {

    public static void main(String[] args) {
        // Declare and initialize a 1D integer array using an array literal.
        int[] marks = {85, 90, 78, 88, 92};

        System.out.println("Array Length     : " + marks.length);
        System.out.println("First Element    : " + marks[0]); // Indexing starts at 0

        // Modify an element at a specific index.
        marks[2] = 95;
        System.out.println("Updated Element  : marks[2] = " + marks[2]);

        int total = 0;
        System.out.print("All Elements     : ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i]);
            if (i < marks.length - 1) {
                System.out.print(" ");
            }
            total += marks[i];
        }

        // Cast total to double to preserve fractional precision during division.
        double average = (double) total / marks.length;

        System.out.println();
        System.out.println("Total Marks      : " + total);
        System.out.println("Average Marks    : " + average);
    }
}
