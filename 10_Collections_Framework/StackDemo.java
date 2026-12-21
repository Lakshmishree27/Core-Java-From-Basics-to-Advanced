/*
 * Topic       : Collections Framework
 * Program     : StackDemo.java
 * Objective   : Demonstrate Stack (LIFO - Last In, First Out) operations:
 *               push, peek, pop, search, and empty.
 * Compile     : javac StackDemo.java
 * Run         : java StackDemo
 * Sample Output:
 * === Stack (LIFO) Demo ===
 * Stack after pushes : [Home, Products, Cart, Checkout]
 * Top element (peek) : Checkout
 * Position of 'Cart' : 2
 * Popped element     : Checkout
 * Stack after pop    : [Home, Products, Cart]
 * Is stack empty?    : false
 * Popping remaining elements:
 * - Cart
 * - Products
 * - Home
 * Is stack empty now?: true
 */

import java.util.Stack;

public class StackDemo {

    public static void main(String[] args) {
        System.out.println("=== Stack (LIFO) Demo ===");

        // Browser history example using LIFO stack
        Stack<String> history = new Stack<>();
        history.push("Home");
        history.push("Products");
        history.push("Cart");
        history.push("Checkout");

        System.out.println("Stack after pushes : " + history);
        System.out.println("Top element (peek) : " + history.peek());

        // search() returns 1-based distance from the top of the stack
        System.out.println("Position of 'Cart' : " + history.search("Cart"));

        System.out.println("Popped element     : " + history.pop());
        System.out.println("Stack after pop    : " + history);
        System.out.println("Is stack empty?    : " + history.empty());

        System.out.println("Popping remaining elements:");
        while (!history.empty()) {
            System.out.println("- " + history.pop());
        }

        System.out.println("Is stack empty now?: " + history.empty());
    }
}
