/*
 * Topic      : Java 8 Features
 * Program    : FunctionDemo.java
 * Objective  : Demonstrate java.util.function.Function using apply(), andThen(), and compose().
 * Compile    : javac FunctionDemo.java
 * Run        : java FunctionDemo
 * Sample Output:
 * === Function<T, R> Functional Interface Demo ===
 * Length of 'Core Java'       : 9
 * (5 * 2) + 10 using andThen  : 20
 * (5 + 10) * 2 using compose  : 30
 * Cleaned label               : JAVA 8
 */

import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        System.out.println("=== Function<T, R> Functional Interface Demo ===");

        // 1. apply(): transform String -> Integer
        Function<String, Integer> stringLength = text -> text.length();
        System.out.println("Length of 'Core Java'       : " + stringLength.apply("Core Java"));

        Function<Integer, Integer> doubleIt = n -> n * 2;
        Function<Integer, Integer> addTen = n -> n + 10;

        // 2. andThen(): executes doubleIt FIRST, then passes result to addTen
        int andThenResult = doubleIt.andThen(addTen).apply(5);
        System.out.println("(5 * 2) + 10 using andThen  : " + andThenResult);

        // 3. compose(): executes addTen FIRST, then passes result to doubleIt
        int composeResult = doubleIt.compose(addTen).apply(5);
        System.out.println("(5 + 10) * 2 using compose  : " + composeResult);

        // 4. Chaining string transformations
        Function<String, String> trimText = String::trim;
        Function<String, String> toUpper = String::toUpperCase;
        System.out.println("Cleaned label               : " + trimText.andThen(toUpper).apply("  java 8  "));
    }
}
