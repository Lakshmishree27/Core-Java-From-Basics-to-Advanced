/*
 * Topic       : Collections Framework
 * Program     : ArrayListDemo.java
 * Objective   : Demonstrate basic ArrayList operations including add, get, set,
 *               remove, contains, size, sorting, and iteration.
 * Compile     : javac ArrayListDemo.java
 * Run         : java ArrayListDemo
 * Sample Output:
 * === ArrayList Demo ===
 * Initial list          : [Java, Python, C++, JavaScript, Java]
 * Element at index 1    : Python
 * After updating index 2: [Java, Python, Go, JavaScript, Java]
 * After removing index 4: [Java, Python, Go, JavaScript]
 * Contains "Java"?      : true
 * List size             : 4
 * Sorted list           : [Go, Java, JavaScript, Python]
 * Iterating with for-each:
 * - Go
 * - Java
 * - JavaScript
 * - Python
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {
        System.out.println("=== ArrayList Demo ===");

        // ArrayList preserves insertion order and allows duplicate elements
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("JavaScript");
        languages.add("Java"); // duplicate allowed

        System.out.println("Initial list          : " + languages);
        System.out.println("Element at index 1    : " + languages.get(1));

        // Update element at index 2
        languages.set(2, "Go");
        System.out.println("After updating index 2: " + languages);

        // Remove duplicate element at index 4
        languages.remove(4);
        System.out.println("After removing index 4: " + languages);

        System.out.println("Contains \"Java\"?      : " + languages.contains("Java"));
        System.out.println("List size             : " + languages.size());

        // Sort alphabetically using Collections.sort
        Collections.sort(languages);
        System.out.println("Sorted list           : " + languages);

        System.out.println("Iterating with for-each:");
        for (String lang : languages) {
            System.out.println("- " + lang);
        }
    }
}
