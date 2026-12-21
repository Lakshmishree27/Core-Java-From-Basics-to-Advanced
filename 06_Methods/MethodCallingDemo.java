/*
 * Topic         : Methods
 * Program       : MethodCallingDemo.java
 * Objective     : Demonstrate calling static methods directly, calling instance methods
 *                 through an object, and chaining method calls.
 * Compile       : javac MethodCallingDemo.java
 * Run           : java MethodCallingDemo
 * Sample Output :
 * Step 1: Entering main()
 * Step 2: Inside stepOne()
 * Step 3: Inside stepTwo()
 * Step 4: Back in main()
 * Instance method result (square of 6): 36
 * Chained calculation ((5 + 3) * 2)   : 16
 */

public class MethodCallingDemo {

    // Static method calling another static method (illustrates the call stack)
    public static void stepOne() {
        System.out.println("Step 2: Inside stepOne()");
        stepTwo();
    }

    public static void stepTwo() {
        System.out.println("Step 3: Inside stepTwo()");
    }

    // Instance method (requires an object of MethodCallingDemo to be called)
    public int square(int number) {
        return number * number;
    }

    // Helper methods for demonstrating nested/chained calls
    public static int add(int a, int b) {
        return a + b;
    }

    public static int doubleValue(int value) {
        return value * 2;
    }

    public static void main(String[] args) {
        System.out.println("Step 1: Entering main()");
        // Direct static method call within the same class
        stepOne();
        System.out.println("Step 4: Back in main()");

        // Create an object to call an instance method
        MethodCallingDemo demo = new MethodCallingDemo();
        System.out.println("Instance method result (square of 6): " + demo.square(6));

        // Passing the return value of one method directly into another
        int result = doubleValue(add(5, 3));
        System.out.println("Chained calculation ((5 + 3) * 2)   : " + result);
    }
}
