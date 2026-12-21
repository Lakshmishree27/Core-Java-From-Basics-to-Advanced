/*
 * Topic         : 02_Control_Statements
 * Program       : WhileLoopDemo.java
 * Objective     : Use a while loop to reverse the digits of an integer number.
 * Compile       : javac WhileLoopDemo.java
 * Run           : java WhileLoopDemo
 * Sample Output :
 * Original number : 12345
 * Reversed number : 54321
 * Countdown       : 5 4 3 2 1 Liftoff!
 */

public class WhileLoopDemo {

    public static void main(String[] args) {
        int original = 12345;
        int temp = original;
        int reversed = 0;

        // While loop checks the condition BEFORE each iteration.
        while (temp != 0) {
            int digit = temp % 10;           // Extract the last digit
            reversed = reversed * 10 + digit; // Append digit to reversed number
            temp /= 10;                      // Remove the last digit
        }

        System.out.println("Original number : " + original);
        System.out.println("Reversed number : " + reversed);

        System.out.print("Countdown       : ");
        int count = 5;
        while (count >= 1) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println("Liftoff!");
    }
}
