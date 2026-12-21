/*
 * Topic         : Methods
 * Program       : VarargsDemo.java
 * Objective     : Demonstrate variable-length arguments (varargs) alone and combined
 *                 with regular parameters.
 * Compile       : javac VarargsDemo.java
 * Run           : java VarargsDemo
 * Sample Output :
 * sum()              : 0
 * sum(10, 20)        : 30
 * sum(1, 2, 3, 4, 5) : 15
 * Average for Math   : 85.0
 * Average for Science: 90.0
 * No scores provided for History
 */

public class VarargsDemo {

    // Varargs parameter (int... numbers) behaves like an int[] inside the method
    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Rule: A method may have only ONE varargs parameter, and it MUST be the last parameter
    public static void printAverage(String subject, int... scores) {
        if (scores.length == 0) {
            System.out.println("No scores provided for " + subject);
            return;
        }
        int total = sum(scores); // A varargs array can be passed straight to another varargs method
        double avg = (double) total / scores.length;
        System.out.println("Average for " + subject + ": " + avg);
    }

    public static void main(String[] args) {
        // Zero, two, or many arguments are all valid
        System.out.println("sum()              : " + sum());
        System.out.println("sum(10, 20)        : " + sum(10, 20));
        System.out.println("sum(1, 2, 3, 4, 5) : " + sum(1, 2, 3, 4, 5));

        printAverage("Math", 80, 90, 85);
        printAverage("Science", 92, 88);
        printAverage("History");
    }
}
