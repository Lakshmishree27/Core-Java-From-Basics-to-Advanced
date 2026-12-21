/*
 * Topic         : Methods
 * Program       : RecursionDemo.java
 * Objective     : Demonstrate recursion with factorial, Fibonacci series, and sum of digits.
 * Compile       : javac RecursionDemo.java
 * Run           : java RecursionDemo
 * Sample Output :
 * Factorial of 5     : 120
 * Fibonacci (first 8): 0 1 1 2 3 5 8 13
 * Sum of digits(4529): 20
 */

public class RecursionDemo {

    // 1. Factorial: n! = n * (n - 1)! with base case 0! = 1, 1! = 1
    public static long factorial(int n) {
        if (n <= 1) {
            return 1; // Base case stops recursion
        }
        return n * factorial(n - 1); // Recursive call
    }

    // 2. Fibonacci: F(n) = F(n - 1) + F(n - 2) with base cases F(0) = 0, F(1) = 1
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base case
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Sum of digits: last digit (n % 10) + sumOfDigits(remaining digits n / 10)
    public static int sumOfDigits(int n) {
        if (n < 0) {
            n = -n;
        }
        if (n == 0) {
            return 0; // Base case
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static void main(String[] args) {
        int factInput = 5;
        System.out.println("Factorial of " + factInput + "     : " + factorial(factInput));

        int fibTerms = 8;
        System.out.print("Fibonacci (first " + fibTerms + "):");
        for (int i = 0; i < fibTerms; i++) {
            System.out.print(" " + fibonacci(i));
        }
        System.out.println();

        int digitsInput = 4529;
        System.out.println("Sum of digits(" + digitsInput + "): " + sumOfDigits(digitsInput));
    }
}
