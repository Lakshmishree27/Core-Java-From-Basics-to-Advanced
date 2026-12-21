/*
 * Topic      : Advanced Java Concepts
 * Program    : GenericsDemo.java
 * Objective  : Demonstrate a generic class, a generic method, and a bounded type parameter
 *              (<T extends Number>) for compile-time type safety and reusability.
 * Compile    : javac GenericsDemo.java
 * Run        : java GenericsDemo
 * Sample Output:
 * === Java Generics Demo ===
 * String Box  : Box{value='Core Java'}
 * Integer Box : Box{value=42}
 * Array items : [Red, Green, Blue]
 * Sum of Integers : 60.0
 * Sum of Doubles  : 7.5
 */

import java.util.Arrays;
import java.util.List;

// Generic class: T is a placeholder replaced by a real type when instantiated
class GdBox<T> {
    private final T value;

    public GdBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (value instanceof String) {
            return "Box{value='" + value + "'}";
        }
        return "Box{value=" + value + "}";
    }
}

public class GenericsDemo {
    // Generic method with its own type parameter <E>
    public static <E> void printArray(String label, E[] items) {
        System.out.println(label + Arrays.toString(items));
    }

    // Bounded type parameter: accepts ONLY subclasses of Number (Integer, Double, etc.)
    public static <T extends Number> double sumNumbers(List<T> numbers) {
        double total = 0.0;
        for (T number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=== Java Generics Demo ===");

        GdBox<String> stringBox = new GdBox<String>("Core Java");
        GdBox<Integer> intBox = new GdBox<Integer>(42);
        System.out.println("String Box  : " + stringBox);
        System.out.println("Integer Box : " + intBox);

        String[] colors = {"Red", "Green", "Blue"};
        printArray("Array items : ", colors);

        List<Integer> ints = Arrays.asList(10, 20, 30);
        List<Double> doubles = Arrays.asList(2.5, 5.0);
        System.out.println("Sum of Integers : " + sumNumbers(ints));
        System.out.println("Sum of Doubles  : " + sumNumbers(doubles));
    }
}
