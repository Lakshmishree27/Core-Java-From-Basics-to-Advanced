/*
 * Topic       : Collections Framework
 * Program     : IteratorDemo.java
 * Objective   : Demonstrate traversing a collection using Iterator and safely
 *               removing elements during iteration with iterator.remove() to
 *               avoid ConcurrentModificationException.
 * Compile     : javac IteratorDemo.java
 * Run         : java IteratorDemo
 * Sample Output:
 * === Iterator Demo ===
 * Original scores : [45, 78, 32, 90, 50, 29]
 * Checking elements:
 *   Removed failing score: 45
 *   Kept passing score   : 78
 *   Removed failing score: 32
 *   Kept passing score   : 90
 *   Kept passing score   : 50
 *   Removed failing score: 29
 * Passing scores  : [78, 90, 50]
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {

    public static void main(String[] args) {
        System.out.println("=== Iterator Demo ===");

        List<Integer> scores = new ArrayList<>(Arrays.asList(45, 78, 32, 90, 50, 29));
        System.out.println("Original scores : " + scores);

        // Obtain an Iterator for safe traversal and removal
        Iterator<Integer> iterator = scores.iterator();

        System.out.println("Checking elements:");
        while (iterator.hasNext()) {
            int score = iterator.next();
            if (score < 50) {
                // Safe removal during iteration (never use scores.remove() inside for-each)
                iterator.remove();
                System.out.println("  Removed failing score: " + score);
            } else {
                System.out.println("  Kept passing score   : " + score);
            }
        }

        System.out.println("Passing scores  : " + scores);
    }
}
