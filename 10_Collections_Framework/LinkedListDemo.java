/*
 * Topic       : Collections Framework
 * Program     : LinkedListDemo.java
 * Objective   : Demonstrate LinkedList operations including addFirst, addLast,
 *               getFirst, getLast, removeFirst, removeLast, and queue usage.
 * Compile     : javac LinkedListDemo.java
 * Run         : java LinkedListDemo
 * Sample Output:
 * === LinkedList Demo ===
 * Initial tasks         : [Code, Test]
 * After addFirst/Last   : [Design, Code, Test, Deploy]
 * First task            : Design
 * Last task             : Deploy
 * Removed first         : Design
 * Removed last          : Deploy
 * Remaining tasks       : [Code, Test]
 * Peek next (Queue)     : Code
 * Poll next (Queue)     : Code
 * Final tasks           : [Test]
 */

import java.util.LinkedList;

public class LinkedListDemo {

    public static void main(String[] args) {
        System.out.println("=== LinkedList Demo ===");

        // LinkedList implements both List and Deque (double-ended queue)
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Code");
        tasks.add("Test");
        System.out.println("Initial tasks         : " + tasks);

        // Fast insertions at both ends
        tasks.addFirst("Design");
        tasks.addLast("Deploy");
        System.out.println("After addFirst/Last   : " + tasks);

        System.out.println("First task            : " + tasks.getFirst());
        System.out.println("Last task             : " + tasks.getLast());

        // Remove from both ends
        System.out.println("Removed first         : " + tasks.removeFirst());
        System.out.println("Removed last          : " + tasks.removeLast());
        System.out.println("Remaining tasks       : " + tasks);

        // Queue-style operations
        System.out.println("Peek next (Queue)     : " + tasks.peek());
        System.out.println("Poll next (Queue)     : " + tasks.poll());
        System.out.println("Final tasks           : " + tasks);
    }
}
