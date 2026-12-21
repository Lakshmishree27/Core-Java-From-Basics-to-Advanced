/*
 * Topic         : 02_Control_Statements
 * Program       : DoWhileLoopDemo.java
 * Objective     : Demonstrate that a do-while loop always executes its body at least once.
 * Compile       : javac DoWhileLoopDemo.java
 * Run           : java DoWhileLoopDemo
 * Sample Output :
 * Printing 1 to 5 using do-while:
 * 1 2 3 4 5
 *
 * Condition initially false demonstration:
 * Executed once even though count (10) is not less than 5.
 */

public class DoWhileLoopDemo {

    public static void main(String[] args) {
        int i = 1;

        System.out.println("Printing 1 to 5 using do-while:");
        // Body runs first, then condition is checked.
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 5);

        System.out.println();
        System.out.println();
        System.out.println("Condition initially false demonstration:");

        int count = 10;
        do {
            System.out.println("Executed once even though count (" + count + ") is not less than 5.");
        } while (count < 5);
    }
}
