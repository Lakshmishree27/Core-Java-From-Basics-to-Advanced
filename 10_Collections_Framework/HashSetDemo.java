/*
 * Topic       : Collections Framework
 * Program     : HashSetDemo.java
 * Objective   : Demonstrate HashSet which stores unique elements with no
 *               guaranteed order and allows a single null element.
 * Compile     : javac HashSetDemo.java
 * Run         : java HashSetDemo
 * Sample Output:
 * === HashSet Demo ===
 * Added 'Java' again?   : false
 * HashSet contents      : [Java, Python, Kotlin, C++] (order may vary)
 * Size (unique items)   : 4
 * Contains 'Python'?    : true
 * After removing 'C++'  : [Java, Python, Kotlin] (order may vary)
 * Note: HashSet prevents duplicates and does not maintain insertion order.
 */

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

    public static void main(String[] args) {
        System.out.println("=== HashSet Demo ===");

        Set<String> skills = new HashSet<>();
        skills.add("Java");
        skills.add("Python");
        skills.add("C++");
        skills.add("Kotlin");

        // Duplicate entries are ignored; add() returns false
        boolean addedAgain = skills.add("Java");
        System.out.println("Added 'Java' again?   : " + addedAgain);

        System.out.println("HashSet contents      : " + skills);
        System.out.println("Size (unique items)   : " + skills.size());
        System.out.println("Contains 'Python'?    : " + skills.contains("Python"));

        skills.remove("C++");
        System.out.println("After removing 'C++'  : " + skills);

        System.out.println("Note: HashSet prevents duplicates and does not maintain insertion order.");
    }
}
