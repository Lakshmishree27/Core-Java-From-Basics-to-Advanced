/*
 * Topic       : Collections Framework
 * Program     : LinkedHashSetDemo.java
 * Objective   : Demonstrate LinkedHashSet which stores unique elements while
 *               strictly preserving insertion order.
 * Compile     : javac LinkedHashSetDemo.java
 * Run         : java LinkedHashSetDemo
 * Sample Output:
 * === LinkedHashSet Demo ===
 * Insertion order kept : [Mumbai, Delhi, Bengaluru, Chennai]
 * Added duplicate 'Delhi'? : false
 * Size                 : 4
 * After removing 'Delhi': [Mumbai, Bengaluru, Chennai]
 * Iterating in insertion order:
 * - Mumbai
 * - Bengaluru
 * - Chennai
 */

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo {

    public static void main(String[] args) {
        System.out.println("=== LinkedHashSet Demo ===");

        // LinkedHashSet combines uniqueness (HashSet) with predictable insertion order
        Set<String> cities = new LinkedHashSet<>();
        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Bengaluru");
        cities.add("Chennai");

        System.out.println("Insertion order kept : " + cities);

        boolean duplicateAdded = cities.add("Delhi");
        System.out.println("Added duplicate 'Delhi'? : " + duplicateAdded);
        System.out.println("Size                 : " + cities.size());

        cities.remove("Delhi");
        System.out.println("After removing 'Delhi': " + cities);

        System.out.println("Iterating in insertion order:");
        for (String city : cities) {
            System.out.println("- " + city);
        }
    }
}
