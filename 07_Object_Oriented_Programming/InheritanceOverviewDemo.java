/*
 * Topic         : Object-Oriented Programming
 * Program       : InheritanceOverviewDemo.java
 * Objective     : Introduce inheritance (IS-A relationship) showing how a subclass
 *                 reuses fields and methods from a superclass and adds its own behavior.
 * Compile       : javac InheritanceOverviewDemo.java
 * Run           : java InheritanceOverviewDemo
 * Sample Output :
 * Vehicle moving...
 * Type: Four-Wheeler | Brand: Hyundai
 * Doors: 4 | Honking: Beep! Beep!
 * IS-A check (car instanceof OverviewVehicle): true
 */

// Superclass (Parent)
class OverviewVehicle {
    String type;
    String brand;

    void move() {
        System.out.println("Vehicle moving...");
    }

    void showBasicInfo() {
        System.out.println("Type: " + type + " | Brand: " + brand);
    }
}

// Subclass (Child) inherits from OverviewVehicle using 'extends'
class OverviewCar extends OverviewVehicle {
    int doors;

    void honk() {
        System.out.println("Doors: " + doors + " | Honking: Beep! Beep!");
    }
}

public class InheritanceOverviewDemo {
    public static void main(String[] args) {
        OverviewCar car = new OverviewCar();
        // Inherited fields
        car.type = "Four-Wheeler";
        car.brand = "Hyundai";
        // Subclass-specific field
        car.doors = 4;

        // Inherited methods
        car.move();
        car.showBasicInfo();
        // Subclass-specific method
        car.honk();

        System.out.println("IS-A check (car instanceof OverviewVehicle): " + (car instanceof OverviewVehicle));
    }
}
