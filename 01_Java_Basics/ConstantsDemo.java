/*
 * Topic         : 01_Java_Basics
 * Program       : ConstantsDemo.java
 * Objective     : Demonstrate local final constants and class-level static final constants.
 * Compile       : javac ConstantsDemo.java
 * Run           : java ConstantsDemo
 * Sample Output :
 * App Name         : Core Java Trainer
 * Pi Constant      : 3.14159
 * Radius           : 7.0
 * Circle Area      : 153.93791
 * Passing Marks    : 40
 */

public class ConstantsDemo {

    // Class-level constants use 'static final' and UPPER_SNAKE_CASE by convention.
    static final String APP_NAME = "Core Java Trainer";
    static final double PI = 3.14159;

    public static void main(String[] args) {
        // Local final variable: cannot be reassigned after initialization.
        final int PASSING_MARKS = 40;
        double radius = 7.0;
        double area = PI * radius * radius;

        // Uncommenting the line below would cause a compile-time error:
        // PASSING_MARKS = 50;

        System.out.println("App Name         : " + APP_NAME);
        System.out.println("Pi Constant      : " + PI);
        System.out.println("Radius           : " + radius);
        System.out.println("Circle Area      : " + area);
        System.out.println("Passing Marks    : " + PASSING_MARKS);
    }
}
