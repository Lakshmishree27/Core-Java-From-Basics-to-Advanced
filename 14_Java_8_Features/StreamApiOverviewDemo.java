/*
 * Topic      : Java 8 Features
 * Program    : StreamApiOverviewDemo.java
 * Objective  : Provide an end-to-end overview of the Java 8 Stream API:
 *              stream creation, intermediate operations, terminal operations, and collect().
 * Compile    : javac StreamApiOverviewDemo.java
 * Run        : java StreamApiOverviewDemo
 * Sample Output:
 * === Stream API Overview Demo ===
 * From List (distinct, sorted, >3 chars): [JAVA, KOTLIN, PYTHON, SCALA]
 * From Array (sum)                        : 150
 * From Stream.of (count)                  : 3
 * Uppercase joined string                 : JAVA, PYTHON, GO
 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiOverviewDemo {
    public static void main(String[] args) {
        System.out.println("=== Stream API Overview Demo ===");

        // 1. Stream creation from a Collection + intermediate ops + collect()
        List<String> languages = Arrays.asList("java", "go", "python", "java", "scala", "kotlin", "c");
        List<String> processed = languages.stream()
            .filter(lang -> lang.length() > 3) // Intermediate: keep length > 3
            .distinct()                         // Intermediate: remove duplicates
            .map(String::toUpperCase)           // Intermediate: transform to uppercase
            .sorted()                           // Intermediate: natural alphabetical order
            .collect(Collectors.toList());      // Terminal: collect into a new List
        System.out.println("From List (distinct, sorted, >3 chars): " + processed);

        // 2. Stream creation from an array
        int[] scores = {10, 20, 30, 40, 50};
        int sum = Arrays.stream(scores).sum(); // Terminal: sum()
        System.out.println("From Array (sum)                        : " + sum);

        // 3. Stream creation using Stream.of()
        long count = Stream.of("Alpha", "Beta", "Gamma").count(); // Terminal: count()
        System.out.println("From Stream.of (count)                  : " + count);

        // 4. Collecting stream elements into a single joined String
        String joined = Stream.of("Java", "Python", "Go")
            .map(String::toUpperCase)
            .collect(Collectors.joining(", "));
        System.out.println("Uppercase joined string                 : " + joined);
    }
}
