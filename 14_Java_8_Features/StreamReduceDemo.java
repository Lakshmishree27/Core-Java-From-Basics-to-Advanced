/*
 * Topic      : Java 8 Features
 * Program    : StreamReduceDemo.java
 * Objective  : Demonstrate aggregating stream elements into a single result using
 *              Stream.reduce() with and without an identity value.
 * Compile    : javac StreamReduceDemo.java
 * Run        : java StreamReduceDemo
 * Sample Output:
 * === Stream.reduce() Demo ===
 * Numbers             : [5, 10, 15, 20]
 * Sum (with identity) : 50
 * Product             : 15000
 * Maximum (Optional)  : 20
 * Concatenated words  : Java - Streams - Reduce
 */

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamReduceDemo {
    public static void main(String[] args) {
        System.out.println("=== Stream.reduce() Demo ===");

        List<Integer> numbers = Arrays.asList(5, 10, 15, 20);
        System.out.println("Numbers             : " + numbers);

        // 1. Sum using identity 0 and accumulator lambda
        int sum = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println("Sum (with identity) : " + sum);

        // 2. Product using identity 1
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product             : " + product);

        // 3. Max without identity returns Optional<Integer> (safe for empty streams)
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        System.out.println("Maximum (Optional)  : " + max.orElse(-1));

        // 4. Reducing strings into a formatted sentence
        List<String> words = Arrays.asList("Java", "Streams", "Reduce");
        String sentence = words.stream().reduce((w1, w2) -> w1 + " - " + w2).orElse("");
        System.out.println("Concatenated words  : " + sentence);
    }
}
