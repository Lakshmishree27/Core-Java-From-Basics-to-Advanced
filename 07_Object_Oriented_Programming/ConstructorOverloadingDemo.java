/*
 * Topic         : Object-Oriented Programming
 * Program       : ConstructorOverloadingDemo.java
 * Objective     : Demonstrate multiple constructors in the same class with different
 *                 parameter lists (constructor overloading).
 * Compile       : javac ConstructorOverloadingDemo.java
 * Run           : java ConstructorOverloadingDemo
 * Sample Output :
 * Product [code=N/A, name=Unknown, price=0.0]
 * Product [code=P101, name=Notebook, price=0.0]
 * Product [code=P102, name=Mechanical Keyboard, price=79.99]
 */

class OverloadProduct {
    String code;
    String name;
    double price;

    // 1. No-argument constructor
    OverloadProduct() {
        this.code = "N/A";
        this.name = "Unknown";
        this.price = 0.0;
    }

    // 2. Two-argument constructor
    OverloadProduct(String code, String name) {
        this.code = code;
        this.name = name;
        this.price = 0.0;
    }

    // 3. Three-argument constructor
    OverloadProduct(String code, String name, double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    void print() {
        System.out.println("Product [code=" + code + ", name=" + name + ", price=" + price + "]");
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        OverloadProduct p1 = new OverloadProduct();
        OverloadProduct p2 = new OverloadProduct("P101", "Notebook");
        OverloadProduct p3 = new OverloadProduct("P102", "Mechanical Keyboard", 79.99);

        p1.print();
        p2.print();
        p3.print();
    }
}
