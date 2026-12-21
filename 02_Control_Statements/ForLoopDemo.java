/*
 * Topic         : 02_Control_Statements
 * Program       : ForLoopDemo.java
 * Objective     : Use a for loop to print numbers 1 to 5 and compute their sum and a multiplication table.
 * Compile       : javac ForLoopDemo.java
 * Run           : java ForLoopDemo
 * Sample Output :
 * Counting from 1 to 5:
 * 1 2 3 4 5
 * Sum of 1 to 5 = 15
 *
 * Multiplication Table of 4:
 * 4 x 1 = 4
 * 4 x 2 = 8
 * 4 x 3 = 12
 * 4 x 4 = 16
 * 4 x 5 = 20
 */

public class ForLoopDemo {

    public static void main(String[] args) {
        int sum = 0;

        System.out.println("Counting from 1 to 5:");
        // for (initialization; condition; update)
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println();
        System.out.println("Sum of 1 to 5 = " + sum);

        System.out.println();
        int multiplier = 4;
        System.out.println("Multiplication Table of " + multiplier + ":");
        for (int i = 1; i <= 5; i++) {
            System.out.println(multiplier + " x " + i + " = " + (multiplier * i));
        }
    }
}
