/*
 * Topic         : 04_Arrays
 * Program       : MatrixAddition.java
 * Objective     : Add two 2D matrices of identical dimensions and display the result.
 * Compile       : javac MatrixAddition.java
 * Run           : java MatrixAddition
 * Sample Output :
 * Matrix A:
 * 1 2 3
 * 4 5 6
 *
 * Matrix B:
 * 6 5 4
 * 3 2 1
 *
 * Sum (Matrix A + Matrix B):
 * 7 7 7
 * 7 7 7
 */

public class MatrixAddition {

    // Helper method to print a 2D integer matrix cleanly.
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j]);
                if (j < matrix[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] matrixB = {
            {6, 5, 4},
            {3, 2, 1}
        };

        int rows = matrixA.length;
        int cols = matrixA[0].length;
        int[][] sum = new int[rows][cols];

        // Add corresponding elements at position [i][j].
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        System.out.println("Matrix A:");
        printMatrix(matrixA);

        System.out.println();
        System.out.println("Matrix B:");
        printMatrix(matrixB);

        System.out.println();
        System.out.println("Sum (Matrix A + Matrix B):");
        printMatrix(sum);
    }
}
