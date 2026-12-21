/*
 * Topic         : Object-Oriented Programming
 * Program       : ConstructorsDemo.java
 * Objective     : Show how constructors run automatically when an object is created
 *                 to initialize its fields into a valid state.
 * Compile       : javac ConstructorsDemo.java
 * Run           : java ConstructorsDemo
 * Sample Output :
 * Constructor called for: Clean Code
 * Constructor called for: Effective Java
 * Title: Clean Code | Author: Robert Martin | Price: 45.0
 * Title: Effective Java | Author: Joshua Bloch | Price: 55.5
 */

class CtorBook {
    String title;
    String author;
    double price;

    // Constructor has the exact same name as the class and NO return type
    CtorBook(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        System.out.println("Constructor called for: " + title);
    }

    void display() {
        System.out.println("Title: " + title + " | Author: " + author + " | Price: " + price);
    }
}

public class ConstructorsDemo {
    public static void main(String[] args) {
        // 'new' allocates memory and immediately invokes the constructor
        CtorBook book1 = new CtorBook("Clean Code", "Robert Martin", 45.0);
        CtorBook book2 = new CtorBook("Effective Java", "Joshua Bloch", 55.5);

        book1.display();
        book2.display();
    }
}
