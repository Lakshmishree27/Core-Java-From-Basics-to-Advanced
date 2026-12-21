/*
 * Topic      : Java 8 Features
 * Program    : StreamFilterDemo.java
 * Objective  : Show how to filter collections and custom objects declaratively using Stream.filter().
 * Compile    : javac StreamFilterDemo.java
 * Run        : java StreamFilterDemo
 * Sample Output:
 * === Stream.filter() Demo ===
 * Even numbers       : [12, 24, 36, 48]
 * Passed students    : [Aarav (85), Diya (92), Meera (74)]
 * Names starting 'A' : [Aarav, Ananya]
 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class SfStudent {
    private final String name;
    private final int marks;

    public SfStudent(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class StreamFilterDemo {
    public static void main(String[] args) {
        System.out.println("=== Stream.filter() Demo ===");

        // 1. Filter even numbers from a list
        List<Integer> numbers = Arrays.asList(7, 12, 19, 24, 31, 36, 48, 53);
        List<Integer> evens = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers       : " + evens);

        // 2. Filter objects based on a numeric condition
        List<SfStudent> students = Arrays.asList(
            new SfStudent("Aarav", 85),
            new SfStudent("Kabir", 42),
            new SfStudent("Diya", 92),
            new SfStudent("Rohan", 38),
            new SfStudent("Meera", 74)
        );

        List<SfStudent> passed = students.stream()
            .filter(s -> s.getMarks() >= 50)
            .collect(Collectors.toList());
        System.out.println("Passed students    : " + passed);

        // 3. Filter strings by prefix
        List<String> names = Arrays.asList("Aarav", "Bhavna", "Ananya", "Chirag");
        List<String> aNames = names.stream()
            .filter(name -> name.startsWith("A"))
            .collect(Collectors.toList());
        System.out.println("Names starting 'A' : " + aNames);
    }
}
