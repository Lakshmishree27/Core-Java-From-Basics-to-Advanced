/*
 * Topic         : 02_Control_Statements
 * Program       : NestedLoopsDemo.java
 * Objective     : Use nested for loops to print a coordinate grid and a small multiplication table.
 * Compile       : javac NestedLoopsDemo.java
 * Run           : java NestedLoopsDemo
 * Sample Output :
 * === 3x3 Coordinate Grid ===
 * (1,1) (1,2) (1,3)
 * (2,1) (2,2) (2,3)
 * (3,1) (3,2) (3,3)
 *
 * === Multiplication Table (1 to 3) ===
 * 1	2	3
 * 2	4	6
 * 3	6	9
 */

public class NestedLoopsDemo {

    public static void main(String[] args) {
        System.out.println("=== 3x3 Coordinate Grid ===");
        // Outer loop controls rows.
        for (int row = 1; row <= 3; row++) {
            // Inner loop runs completely for each iteration of the outer loop.
            for (int col = 1; col <= 3; col++) {
                System.out.print("(" + row + "," + col + ") ");
            }
            System.out.println(); // Move to the next line after finishing a row
        }

        System.out.println();
        System.out.println("=== Multiplication Table (1 to 3) ===");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j));
                if (j < 3) {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }
}
