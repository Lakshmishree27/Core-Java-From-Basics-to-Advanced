/*
 * Topic         : 04_Arrays
 * Program       : MatrixMultiplication.java
 * Objective     : Multiply a 2x3 matrix by a 3x2 matrix to produce a 2x2 result matrix.
 * Compile       : javac MatrixMultiplication.java
 * Run           : java MatrixMultiplication
 * Sample Output :
 * Matrix A (2x3):
 * 1 2 3
 * 4 5 6
 *
 * Matrix B (3x2):
 * 7 8
 * 9 10
 * 11 12
 *
 * Product (A x B, 2x2):
 * 58 64
 * 139 154
 */

public class MatrixMultiplication {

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
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int rowsB = matrixB.length;
        int colsB = matrixB[0].length;

        // Multiplication is only possible when columns of A equal rows of B.
        if (colsA != rowsB) {
            System.out.println("Matrix multiplication not possible: incompatible dimensions.");
            return;
        }

        int[][] product = new int[rowsA][colsB];

        // Compute dot product of row i from A and column j from B.
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    product[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }

        System.out.println("Matrix A (2x3):");
        printMatrix(matrixA);

        System.out.println();
        System.out.println("Matrix B (3x2):");
        printMatrix(matrixB);

        System.out.println();
        System.out.println("Product (A x B, 2x2):");
        printMatrix(product);
    }
}
