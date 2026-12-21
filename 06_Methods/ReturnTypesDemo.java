/*
 * Topic         : Methods
 * Program       : ReturnTypesDemo.java
 * Objective     : Demonstrate different method return types: void, primitive, String, and array.
 * Compile       : javac ReturnTypesDemo.java
 * Run           : java ReturnTypesDemo
 * Sample Output :
 * Logging message: Execution started
 * Rectangle area (double) : 31.5
 * Grade for 86 (char)     : B
 * Full name (String)      : Ravi Kumar
 * First 5 even numbers    : [2, 4, 6, 8, 10]
 */

import java.util.Arrays;

public class ReturnTypesDemo {

    // 1. void return type: performs an action and returns nothing
    public static void logMessage(String message) {
        System.out.println("Logging message: " + message);
    }

    // 2. Primitive double return type
    public static double calculateRectangleArea(double length, double width) {
        return length * width;
    }

    // 3. Primitive char return type with multiple return paths
    public static char getGrade(int score) {
        if (score >= 90) {
            return 'A';
        } else if (score >= 80) {
            return 'B';
        } else if (score >= 70) {
            return 'C';
        } else {
            return 'D';
        }
    }

    // 4. String return type (reference type)
    public static String buildFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    // 5. Array return type
    public static int[] generateEvenNumbers(int count) {
        int[] evens = new int[count];
        for (int i = 0; i < count; i++) {
            evens[i] = (i + 1) * 2;
        }
        return evens;
    }

    public static void main(String[] args) {
        logMessage("Execution started");

        double area = calculateRectangleArea(7.5, 4.2);
        System.out.println("Rectangle area (double) : " + area);

        char grade = getGrade(86);
        System.out.println("Grade for 86 (char)     : " + grade);

        String fullName = buildFullName("Ravi", "Kumar");
        System.out.println("Full name (String)      : " + fullName);

        int[] evens = generateEvenNumbers(5);
        System.out.println("First 5 even numbers    : " + Arrays.toString(evens));
    }
}
