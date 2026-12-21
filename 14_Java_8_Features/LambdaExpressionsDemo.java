/*
 * Topic      : Java 8 Features
 * Program    : LambdaExpressionsDemo.java
 * Objective  : Demonstrate Java 8 lambda expression syntax (no params, single param,
 *              multiple params, block body) and using lambdas with collections.
 * Compile    : javac LambdaExpressionsDemo.java
 * Run        : java LambdaExpressionsDemo
 * Sample Output:
 * === Lambda Expressions Demo ===
 * Greeting        : Hello from a Java 8 Lambda!
 * Square of 6     : 36
 * 15 + 27         : 42
 * 15 * 4          : 60
 * Sorted by length: [Go, Java, Rust, Python]
 */

import java.util.Arrays;
import java.util.List;

// Functional interface with no parameters
@FunctionalInterface
interface LeGreeting {
    void sayHello();
}

// Functional interface with one parameter
@FunctionalInterface
interface LeMathSingle {
    int compute(int value);
}

// Functional interface with two parameters
@FunctionalInterface
interface LeMathPair {
    int operate(int a, int b);
}

public class LambdaExpressionsDemo {
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions Demo ===");

        // 1. No-parameter lambda
        LeGreeting greeting = () -> System.out.println("Greeting        : Hello from a Java 8 Lambda!");
        greeting.sayHello();

        // 2. Single-parameter lambda (parentheses optional)
        LeMathSingle square = x -> x * x;
        System.out.println("Square of 6     : " + square.compute(6));

        // 3. Multi-parameter single-expression lambda
        LeMathPair add = (a, b) -> a + b;
        System.out.println("15 + 27         : " + add.operate(15, 27));

        // 4. Multi-statement lambda using a block body and explicit return
        LeMathPair multiply = (a, b) -> {
            int result = a * b;
            return result;
        };
        System.out.println("15 * 4          : " + multiply.operate(15, 4));

        // 5. Lambda used as a Comparator to sort strings by length
        List<String> languages = Arrays.asList("Python", "Go", "Java", "Rust");
        languages.sort((s1, s2) -> Integer.compare(s1.length(), s2.length()));
        System.out.println("Sorted by length: " + languages);
    }
}
