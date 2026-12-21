/*
 * Topic         : Object-Oriented Programming
 * Program       : ClassesAndObjectsDemo.java
 * Objective     : Demonstrate defining a class (blueprint) with fields and methods
 *                 and instantiating multiple independent objects from it.
 * Compile       : javac ClassesAndObjectsDemo.java
 * Run           : java ClassesAndObjectsDemo
 * Sample Output :
 * --- Car Details ---
 * Brand: Toyota | Model: Corolla | Year: 2022 | Speed: 0 km/h
 * Accelerating by 40 km/h -> Speed: 40 km/h
 *
 * Brand: Honda | Model: Civic | Year: 2024 | Speed: 0 km/h
 * Accelerating by 65 km/h -> Speed: 65 km/h
 */

// Class (blueprint) with unique name for this file
class BasicCar {
    // Instance variables (state)
    String brand;
    String model;
    int year;
    int speed;

    // Instance methods (behavior)
    void showDetails() {
        System.out.println("Brand: " + brand + " | Model: " + model
                + " | Year: " + year + " | Speed: " + speed + " km/h");
    }

    void accelerate(int increment) {
        speed += increment;
        System.out.println("Accelerating by " + increment + " km/h -> Speed: " + speed + " km/h");
    }
}

public class ClassesAndObjectsDemo {
    public static void main(String[] args) {
        System.out.println("--- Car Details ---");

        // Creating the first object
        BasicCar car1 = new BasicCar();
        car1.brand = "Toyota";
        car1.model = "Corolla";
        car1.year = 2022;
        car1.speed = 0;
        car1.showDetails();
        car1.accelerate(40);

        System.out.println();

        // Creating a second independent object
        BasicCar car2 = new BasicCar();
        car2.brand = "Honda";
        car2.model = "Civic";
        car2.year = 2024;
        car2.speed = 0;
        car2.showDetails();
        car2.accelerate(65);
    }
}
