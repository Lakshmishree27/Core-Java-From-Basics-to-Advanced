/*
 * Topic       : Collections Framework
 * Program     : TreeSetDemo.java
 * Objective   : Demonstrate TreeSet which stores unique elements automatically
 *               sorted in natural ascending order and provides navigable methods.
 * Compile     : javac TreeSetDemo.java
 * Run         : java TreeSetDemo
 * Sample Output:
 * === TreeSet Demo ===
 * Sorted unique numbers : [10, 25, 40, 65, 90]
 * First (lowest)        : 10
 * Last (highest)        : 90
 * Higher than 40        : 65
 * Lower than 40         : 25
 * Subset [25, 65)       : [25, 40]
 * Descending order      : [90, 65, 40, 25, 10]
 */

import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {
        System.out.println("=== TreeSet Demo ===");

        // TreeSet sorts elements automatically using a Red-Black Tree
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(90);
        numbers.add(25);
        numbers.add(65);
        numbers.add(25); // duplicate ignored

        System.out.println("Sorted unique numbers : " + numbers);
        System.out.println("First (lowest)        : " + numbers.first());
        System.out.println("Last (highest)        : " + numbers.last());
        System.out.println("Higher than 40        : " + numbers.higher(40));
        System.out.println("Lower than 40         : " + numbers.lower(40));
        System.out.println("Subset [25, 65)       : " + numbers.subSet(25, 65));
        System.out.println("Descending order      : " + numbers.descendingSet());
    }
}
