/*
 * Topic         : Object-Oriented Programming
 * Program       : AbstractClassDemo.java
 * Objective     : Demonstrate abstract classes with constructors, concrete methods,
 *                 and abstract methods implemented by subclasses.
 * Compile       : javac AbstractClassDemo.java
 * Run           : java AbstractClassDemo
 * Sample Output :
 * Shape: Circle | Color: Red | Area: 78.54
 * Shape: Rectangle | Color: Blue | Area: 24.00
 */

// Abstract class cannot be instantiated directly with 'new AbsShape(...)'
abstract class AbsShape {
    String color;

    // Abstract classes can still have constructors invoked via super()
    AbsShape(String color) {
        this.color = color;
    }

    // Abstract method (no body; must be implemented by concrete subclasses)
    abstract double calculateArea();
    abstract String getShapeName();

    // Concrete method shared by all subclasses
    void printSummary() {
        System.out.printf("Shape: %s | Color: %s | Area: %.2f%n",
                getShapeName(), color, calculateArea());
    }
}

class AbsCircle extends AbsShape {
    double radius;

    AbsCircle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    String getShapeName() {
        return "Circle";
    }
}

class AbsRectangle extends AbsShape {
    double width;
    double height;

    AbsRectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return width * height;
    }

    @Override
    String getShapeName() {
        return "Rectangle";
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        AbsShape circle = new AbsCircle("Red", 5.0);
        AbsShape rectangle = new AbsRectangle("Blue", 6.0, 4.0);

        circle.printSummary();
        rectangle.printSummary();
    }
}
