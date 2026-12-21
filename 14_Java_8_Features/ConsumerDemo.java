/*
 * Topic      : Java 8 Features
 * Program    : ConsumerDemo.java
 * Objective  : Demonstrate java.util.function.Consumer using accept() and andThen()
 *              to perform side-effect operations and chain multiple consumers.
 * Compile    : javac ConsumerDemo.java
 * Run        : java ConsumerDemo
 * Sample Output:
 * === Consumer<T> Functional Interface Demo ===
 * Printed: java
 * Chained consumers on list:
 *   Upper  : ALICE
 *   Length : 5
 *   Upper  : BOB
 *   Length : 3
 *   Upper  : CHARLIE
 *   Length : 7
 */

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        System.out.println("=== Consumer<T> Functional Interface Demo ===");

        // Consumer takes an input and returns nothing (void)
        Consumer<String> simplePrinter = text -> System.out.println("Printed: " + text);
        simplePrinter.accept("java");

        // Define two consumers to chain together
        Consumer<String> printUpper = name -> System.out.println("  Upper  : " + name.toUpperCase());
        Consumer<String> printLength = name -> System.out.println("  Length : " + name.length());

        // andThen() runs printUpper first, then printLength for each element
        Consumer<String> combined = printUpper.andThen(printLength);

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("Chained consumers on list:");
        names.forEach(combined);
    }
}
