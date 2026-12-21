/*
 * Topic         : Methods
 * Program       : MethodDeclarationDemo.java
 * Objective     : Show the anatomy of method declarations in Java (access modifier,
 *                 static/instance, return type, name, parameters, body).
 * Compile       : javac MethodDeclarationDemo.java
 * Run           : java MethodDeclarationDemo
 * Sample Output :
 * Welcome to Core Java Methods!
 * Greeting: Hello, Asha!
 * Sum of 12 and 8: 20
 * Is 14 even? true
 */

public class MethodDeclarationDemo {

    // 1. No parameters, no return value (void)
    public static void printBanner() {
        System.out.println("Welcome to Core Java Methods!");
    }

    // 2. With one parameter, no return value (void)
    public static void greetUser(String name) {
        System.out.println("Greeting: Hello, " + name + "!");
    }

    // 3. With two parameters, returns an int value
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // 4. With one parameter, returns a boolean value
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        // Call each declared method with appropriate arguments
        printBanner();
        greetUser("Asha");

        int sum = addNumbers(12, 8);
        System.out.println("Sum of 12 and 8: " + sum);

        boolean evenCheck = isEven(14);
        System.out.println("Is 14 even? " + evenCheck);
    }
}
