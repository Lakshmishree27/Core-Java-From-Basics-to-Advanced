/*
 * Topic       : Collections Framework
 * Program     : VectorDemo.java
 * Objective   : Demonstrate Vector (a legacy synchronized dynamic array) with
 *               add, insert, get, remove, size, and capacity inspection.
 * Compile     : javac VectorDemo.java
 * Run         : java VectorDemo
 * Sample Output:
 * === Vector Demo ===
 * Initial Vector   : [Red, Green, Blue]
 * Size             : 3
 * Capacity         : 3
 * After adding more: [Red, Yellow, Green, Blue, Purple]
 * New Size         : 5
 * New Capacity     : 6
 * Element at 2     : Green
 * After removal    : [Red, Yellow, Blue, Purple]
 * First element    : Red
 * Last element     : Purple
 */

import java.util.Vector;

public class VectorDemo {

    public static void main(String[] args) {
        System.out.println("=== Vector Demo ===");

        // Initial capacity of 3; doubles automatically when exceeded
        Vector<String> colors = new Vector<>(3);
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        System.out.println("Initial Vector   : " + colors);
        System.out.println("Size             : " + colors.size());
        System.out.println("Capacity         : " + colors.capacity());

        // Adding elements beyond initial capacity triggers resizing (doubles to 6)
        colors.add(1, "Yellow");
        colors.add("Purple");

        System.out.println("After adding more: " + colors);
        System.out.println("New Size         : " + colors.size());
        System.out.println("New Capacity     : " + colors.capacity());

        System.out.println("Element at 2     : " + colors.get(2));
        colors.remove("Green");
        System.out.println("After removal    : " + colors);

        System.out.println("First element    : " + colors.firstElement());
        System.out.println("Last element     : " + colors.lastElement());
    }
}
