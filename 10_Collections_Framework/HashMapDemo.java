/*
 * Topic       : Collections Framework
 * Program     : HashMapDemo.java
 * Objective   : Demonstrate HashMap key-value storage, lookup, update, removal,
 *               containsKey/containsValue, and entrySet iteration.
 * Compile     : javac HashMapDemo.java
 * Run         : java HashMapDemo
 * Sample Output:
 * === HashMap Demo ===
 * Roll 102 marks     : 91
 * Updated 102 marks  : 95
 * Contains key 103?  : true
 * Contains value 84? : true
 * Total entries      : 3
 * After removing 101 : 2 entries left
 * All entries (order may vary):
 *   102 -> 95
 *   103 -> 78
 */

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {
        System.out.println("=== HashMap Demo ===");

        // Keys are unique; values may be duplicated
        Map<Integer, Integer> studentMarks = new HashMap<>();
        studentMarks.put(101, 84);
        studentMarks.put(102, 91);
        studentMarks.put(103, 78);

        System.out.println("Roll 102 marks     : " + studentMarks.get(102));

        // Putting an existing key replaces its old value
        studentMarks.put(102, 95);
        System.out.println("Updated 102 marks  : " + studentMarks.get(102));

        System.out.println("Contains key 103?  : " + studentMarks.containsKey(103));
        System.out.println("Contains value 84? : " + studentMarks.containsValue(84));
        System.out.println("Total entries      : " + studentMarks.size());

        studentMarks.remove(101);
        System.out.println("After removing 101 : " + studentMarks.size() + " entries left");

        System.out.println("All entries (order may vary):");
        for (Map.Entry<Integer, Integer> entry : studentMarks.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
