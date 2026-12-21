/*
 * Topic         : 04_Arrays
 * Program       : TwoDimensionalArray.java
 * Objective     : Demonstrate declaring, accessing, and printing a 2D array (matrix) using nested loops.
 * Compile       : javac TwoDimensionalArray.java
 * Run           : java TwoDimensionalArray
 * Sample Output :
 * Number of Rows    : 3
 * Number of Columns : 3
 * Element at [1][2] : 60
 *
 * Matrix Elements:
 * 10 20 30
 * 40 50 60
 * 70 80 90
 *
 * Row Sums:
 * Row 0 Sum = 60
 * Row 1 Sum = 150
 * Row 2 Sum = 240
 */

public class TwoDimensionalArray {

    public static void main(String[] args) {
        // A 2D array is an array of arrays organized as rows and columns.
        int[][] matrix = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        System.out.println("Number of Rows    : " + matrix.length);
        System.out.println("Number of Columns : " + matrix[0].length);
        System.out.println("Element at [1][2] : " + matrix[1][2]);

        System.out.println();
        System.out.println("Matrix Elements:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col]);
                if (col < matrix[row].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Row Sums:");
        for (int row = 0; row < matrix.length; row++) {
            int rowSum = 0;
            for (int col = 0; col < matrix[row].length; col++) {
                rowSum += matrix[row][col];
            }
            System.out.println("Row " + row + " Sum = " + rowSum);
        }
    }
}
