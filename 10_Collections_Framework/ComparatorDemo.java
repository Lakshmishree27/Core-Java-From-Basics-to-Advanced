/*
 * Topic       : Collections Framework
 * Program     : ComparatorDemo.java
 * Objective   : Demonstrate multiple custom sorting strategies using
 *               Comparator<T>, including a classic Comparator class and
 *               concise Java 8 lambda expressions.
 * Compile     : javac ComparatorDemo.java
 * Run         : java ComparatorDemo
 * Sample Output:
 * === Comparator Demo (Multiple Sorting Strategies) ===
 * Sorted by Name (Comparator class):
 *   Product{name='Keyboard', price=1200.0, rating=4.5}
 *   Product{name='Laptop', price=55000.0, rating=4.8}
 *   Product{name='Monitor', price=14000.0, rating=4.6}
 *   Product{name='Mouse', price=600.0, rating=4.3}
 * Sorted by Price Ascending (Lambda):
 *   Product{name='Mouse', price=600.0, rating=4.3}
 *   Product{name='Keyboard', price=1200.0, rating=4.5}
 *   Product{name='Monitor', price=14000.0, rating=4.6}
 *   Product{name='Laptop', price=55000.0, rating=4.8}
 * Sorted by Rating Descending (Lambda):
 *   Product{name='Laptop', price=55000.0, rating=4.8}
 *   Product{name='Monitor', price=14000.0, rating=4.6}
 *   Product{name='Keyboard', price=1200.0, rating=4.5}
 *   Product{name='Mouse', price=600.0, rating=4.3}
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Unique helper class representing a store product
class ComparatorProduct {
    private final String name;
    private final double price;
    private final double rating;

    public ComparatorProduct(String name, double price, double rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + ", rating=" + rating + "}";
    }
}

// Traditional separate Comparator implementation sorting by name
class ProductNameComparator implements Comparator<ComparatorProduct> {
    @Override
    public int compare(ComparatorProduct a, ComparatorProduct b) {
        return a.getName().compareTo(b.getName());
    }
}

public class ComparatorDemo {

    private static void printList(List<ComparatorProduct> products) {
        for (ComparatorProduct p : products) {
            System.out.println("  " + p);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Comparator Demo (Multiple Sorting Strategies) ===");

        List<ComparatorProduct> products = new ArrayList<>();
        products.add(new ComparatorProduct("Laptop", 55000.0, 4.8));
        products.add(new ComparatorProduct("Mouse", 600.0, 4.3));
        products.add(new ComparatorProduct("Keyboard", 1200.0, 4.5));
        products.add(new ComparatorProduct("Monitor", 14000.0, 4.6));

        // 1. Classic Comparator class
        products.sort(new ProductNameComparator());
        System.out.println("Sorted by Name (Comparator class):");
        printList(products);

        // 2. Java 8 lambda expression: ascending by price
        products.sort((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
        System.out.println("Sorted by Price Ascending (Lambda):");
        printList(products);

        // 3. Java 8 lambda expression: descending by rating
        products.sort((p1, p2) -> Double.compare(p2.getRating(), p1.getRating()));
        System.out.println("Sorted by Rating Descending (Lambda):");
        printList(products);
    }
}
