/*
 * Topic      : Java 8 Features
 * Program    : StreamMapDemo.java
 * Objective  : Demonstrate transforming stream elements using Stream.map() and
 *              flattening nested collections with flatMap().
 * Compile    : javac StreamMapDemo.java
 * Run        : java StreamMapDemo
 * Sample Output:
 * === Stream.map() Demo ===
 * Original words   : [java, streams, lambda]
 * Uppercase words  : [JAVA, STREAMS, LAMBDA]
 * Word lengths     : [4, 7, 6]
 * Squared numbers  : [1, 4, 9, 16, 25]
 * Flattened list   : [A, B, C, D, E]
 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMapDemo {
    public static void main(String[] args) {
        System.out.println("=== Stream.map() Demo ===");

        List<String> words = Arrays.asList("java", "streams", "lambda");
        System.out.println("Original words   : " + words);

        // 1. Transform each String to uppercase
        List<String> upperWords = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("Uppercase words  : " + upperWords);

        // 2. Transform String -> Integer (its length)
        List<Integer> lengths = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        System.out.println("Word lengths     : " + lengths);

        // 3. Transform each Integer to its square
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared numbers  : " + squares);

        // 4. Bonus: flatMap() flattens List<List<String>> into List<String>
        List<List<String>> nested = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("C", "D"),
            Arrays.asList("E")
        );
        List<String> flattened = nested.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened list   : " + flattened);
    }
}
