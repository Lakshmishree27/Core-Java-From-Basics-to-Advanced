/*
 * Topic       : Collections Framework
 * Program     : ListIteratorDemo.java
 * Objective   : Demonstrate ListIterator for bidirectional traversal (forward
 *               and backward) as well as updating elements with set() and
 *               inserting elements with add().
 * Compile     : javac ListIteratorDemo.java
 * Run         : java ListIteratorDemo
 * Sample Output:
 * === ListIterator Demo ===
 * Initial list       : [Alpha, Beta, Gamma]
 * Forward traversal (updating 'Beta' and adding 'Delta' after 'Gamma'):
 *   Index 0 -> Alpha
 *   Index 1 -> Beta
 *   Index 2 -> Gamma
 * Modified list      : [Alpha, Beta-Updated, Gamma, Delta]
 * Backward traversal :
 *   Delta
 *   Gamma
 *   Beta-Updated
 *   Alpha
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {

    public static void main(String[] args) {
        System.out.println("=== ListIterator Demo ===");

        List<String> items = new ArrayList<>(Arrays.asList("Alpha", "Beta", "Gamma"));
        System.out.println("Initial list       : " + items);

        // ListIterator works on List implementations and supports both directions
        ListIterator<String> listIterator = items.listIterator();

        System.out.println("Forward traversal (updating 'Beta' and adding 'Delta' after 'Gamma'):");
        while (listIterator.hasNext()) {
            int currentIndex = listIterator.nextIndex();
            String value = listIterator.next();
            System.out.println("  Index " + currentIndex + " -> " + value);

            if (value.equals("Beta")) {
                // Replace the last element returned by next()
                listIterator.set("Beta-Updated");
            } else if (value.equals("Gamma")) {
                // Insert a new element immediately after the current position
                listIterator.add("Delta");
            }
        }

        System.out.println("Modified list      : " + items);

        // Now cursor is at the end, so we can iterate backward immediately
        System.out.println("Backward traversal :");
        while (listIterator.hasPrevious()) {
            System.out.println("  " + listIterator.previous());
        }
    }
}
