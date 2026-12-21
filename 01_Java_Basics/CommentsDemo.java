/*
 * Topic         : 01_Java_Basics
 * Program       : CommentsDemo.java
 * Objective     : Demonstrate single-line, multi-line, and Javadoc comments in Java.
 * Compile       : javac CommentsDemo.java
 * Run           : java CommentsDemo
 * Sample Output :
 * Sum of 8 and 12 = 20
 * Comments are ignored by the Java compiler.
 */

/**
 * CommentsDemo illustrates the three types of comments supported by Java.
 * Javadoc comments (starting with /**) can be converted into HTML documentation
 * using the javadoc tool.
 */
public class CommentsDemo {

    /**
     * Adds two integer values and returns their sum.
     *
     * @param first  the first integer operand
     * @param second the second integer operand
     * @return the sum of first and second
     */
    public static int addNumbers(int first, int second) {
        return first + second;
    }

    public static void main(String[] args) {
        // This is a single-line comment. It runs to the end of this line.
        int a = 8;
        int b = 12;

        /*
         * This is a multi-line (block) comment.
         * It can span across several lines to explain complex logic
         * or temporarily disable a block of code.
         */
        int sum = addNumbers(a, b);

        System.out.println("Sum of " + a + " and " + b + " = " + sum);
        System.out.println("Comments are ignored by the Java compiler.");
    }
}
