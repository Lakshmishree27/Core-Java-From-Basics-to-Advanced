/*
 * Topic      : Java 8 Features
 * Program    : MethodReferencesDemo.java
 * Objective  : Demonstrate all four types of Java 8 method references:
 *              static method, bound instance method, arbitrary object instance method,
 *              and constructor reference.
 * Compile    : javac MethodReferencesDemo.java
 * Run        : java MethodReferencesDemo
 * Sample Output:
 * === Method References Demo ===
 * 1. Static method ref      : 49
 * 2. Instance method ref    : [PREFIX] Hello World
 * 3. Arbitrary object ref   : [alice, bob, charlie]
 * 4. Constructor ref        : Student{name='Priya'}
 */

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

// Helper class for constructor reference
class MrStudent {
    private final String name;

    public MrStudent(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}

// Helper class for bound instance method reference
class MrPrefixFormatter {
    private final String prefix;

    public MrPrefixFormatter(String prefix) {
        this.prefix = prefix;
    }

    public String format(String message) {
        return prefix + " " + message;
    }
}

public class MethodReferencesDemo {
    // Static helper method
    public static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        System.out.println("=== Method References Demo ===");

        // 1. Reference to a static method: ClassName::staticMethod
        Function<Integer, Integer> squareRef = MethodReferencesDemo::square;
        System.out.println("1. Static method ref      : " + squareRef.apply(7));

        // 2. Reference to an instance method of a specific object: instance::method
        MrPrefixFormatter formatter = new MrPrefixFormatter("[PREFIX]");
        Function<String, String> formatRef = formatter::format;
        System.out.println("2. Instance method ref    : " + formatRef.apply("Hello World"));

        // 3. Reference to an instance method of an arbitrary object of a type: ClassName::instanceMethod
        List<String> names = Arrays.asList("charlie", "alice", "bob");
        names.sort(String::compareToIgnoreCase);
        System.out.println("3. Arbitrary object ref   : " + names);

        // 4. Reference to a constructor: ClassName::new
        Function<String, MrStudent> studentFactory = MrStudent::new;
        MrStudent student = studentFactory.apply("Priya");
        System.out.println("4. Constructor ref        : " + student);
    }
}
