/*
 * Topic       : Collections Framework
 * Program     : TreeMapDemo.java
 * Objective   : Demonstrate TreeMap which keeps entries automatically sorted by
 *               key in natural ascending order and supports range queries.
 * Compile     : javac TreeMapDemo.java
 * Run         : java TreeMapDemo
 * Sample Output:
 * === TreeMap Demo ===
 * Sorted entries by country code:
 *   1 -> USA
 *   44 -> UK
 *   61 -> Australia
 *   81 -> Japan
 *   91 -> India
 * First key : 1
 * Last key  : 91
 * SubMap [44, 91) : {44=UK, 61=Australia, 81=Japan}
 */

import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {
        System.out.println("=== TreeMap Demo ===");

        // TreeMap sorts entries by key automatically (ascending)
        TreeMap<Integer, String> dialingCodes = new TreeMap<>();
        dialingCodes.put(91, "India");
        dialingCodes.put(1, "USA");
        dialingCodes.put(81, "Japan");
        dialingCodes.put(44, "UK");
        dialingCodes.put(61, "Australia");

        System.out.println("Sorted entries by country code:");
        for (Map.Entry<Integer, String> entry : dialingCodes.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("First key : " + dialingCodes.firstKey());
        System.out.println("Last key  : " + dialingCodes.lastKey());

        // subMap(fromKey inclusive, toKey exclusive)
        System.out.println("SubMap [44, 91) : " + dialingCodes.subMap(44, 91));
    }
}
