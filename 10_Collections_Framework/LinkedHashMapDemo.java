/*
 * Topic       : Collections Framework
 * Program     : LinkedHashMapDemo.java
 * Objective   : Demonstrate LinkedHashMap which stores unique key-value pairs
 *               while preserving the exact insertion order of keys.
 * Compile     : javac LinkedHashMapDemo.java
 * Run         : java LinkedHashMapDemo
 * Sample Output:
 * === LinkedHashMap Demo ===
 * Insertion-ordered menu:
 *   Coffee -> 40.0
 *   Tea -> 25.0
 *   Sandwich -> 80.0
 *   Muffin -> 55.0
 * Price of Tea : 25.0
 * Updated menu after modifying Tea and removing Coffee:
 *   Tea -> 30.0
 *   Sandwich -> 80.0
 *   Muffin -> 55.0
 */

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

    public static void main(String[] args) {
        System.out.println("=== LinkedHashMap Demo ===");

        // Maintains insertion order of keys
        Map<String, Double> menuPrices = new LinkedHashMap<>();
        menuPrices.put("Coffee", 40.0);
        menuPrices.put("Tea", 25.0);
        menuPrices.put("Sandwich", 80.0);
        menuPrices.put("Muffin", 55.0);

        System.out.println("Insertion-ordered menu:");
        for (Map.Entry<String, Double> entry : menuPrices.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Price of Tea : " + menuPrices.get("Tea"));

        // Updating an existing key keeps its original position in insertion order
        menuPrices.put("Tea", 30.0);
        menuPrices.remove("Coffee");

        System.out.println("Updated menu after modifying Tea and removing Coffee:");
        for (Map.Entry<String, Double> entry : menuPrices.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
