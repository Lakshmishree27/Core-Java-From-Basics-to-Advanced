/*
 * Topic         : Object-Oriented Programming
 * Program       : PolymorphismOverviewDemo.java
 * Objective     : Show both types of polymorphism in Java side-by-side:
 *                 compile-time (overloading) and runtime (overriding).
 * Compile       : javac PolymorphismOverviewDemo.java
 * Run           : java PolymorphismOverviewDemo
 * Sample Output :
 * --- Compile-time Polymorphism (Overloading) ---
 * Area of square (side 5)        : 25
 * Area of rectangle (4 x 6)      : 24
 *
 * --- Runtime Polymorphism (Overriding) ---
 * Drawing a Circle
 * Drawing a Triangle
 */

class PolyOverviewCalculator {
    int area(int side) {
        return side * side;
    }

    int area(int length, int width) {
        return length * width;
    }
}

class PolyOverviewShape {
    void draw() {
        System.out.println("Drawing a generic Shape");
    }
}

class PolyOverviewCircle extends PolyOverviewShape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class PolyOverviewTriangle extends PolyOverviewShape {
    @Override
    void draw() {
        System.out.println("Drawing a Triangle");
    }
}

public class PolymorphismOverviewDemo {
    public static void main(String[] args) {
        System.out.println("--- Compile-time Polymorphism (Overloading) ---");
        PolyOverviewCalculator calc = new PolyOverviewCalculator();
        System.out.println("Area of square (side 5)        : " + calc.area(5));
        System.out.println("Area of rectangle (4 x 6)      : " + calc.area(4, 6));

        System.out.println("\n--- Runtime Polymorphism (Overriding) ---");
        PolyOverviewShape[] shapes = {new PolyOverviewCircle(), new PolyOverviewTriangle()};
        for (PolyOverviewShape shape : shapes) {
            // Same method call produces different behavior based on actual object type
            shape.draw();
        }
    }
}
