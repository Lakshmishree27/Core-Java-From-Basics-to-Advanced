/*
 * Topic         : 02_Control_Statements
 * Program       : IfElseDemo.java
 * Objective     : Use an if-else statement to check whether a user-entered number is even or odd.
 * Compile       : javac IfElseDemo.java
 * Run           : java IfElseDemo
 * Sample Input  :
 * 17
 * Sample Output :
 * Enter an integer: 17
 * 17 is an Odd number.
 */

import java.util.Scanner;

public class IfElseDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        // A number is even if the remainder when divided by 2 is 0.
        if (number % 2 == 0) {
            System.out.println(number + " is an Even number.");
        } else {
            System.out.println(number + " is an Odd number.");
        }

        scanner.close();
    }
}
