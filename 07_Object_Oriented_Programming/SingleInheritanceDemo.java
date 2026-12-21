/*
 * Topic         : Object-Oriented Programming
 * Program       : SingleInheritanceDemo.java
 * Objective     : Demonstrate single inheritance where one child class extends one parent class.
 * Compile       : javac SingleInheritanceDemo.java
 * Run           : java SingleInheritanceDemo
 * Sample Output :
 * Bruno is eating.
 * Bruno is sleeping.
 * Bruno barks: Woof! Woof!
 */

// Parent class
class SingleAnimal {
    String name;

    void eat() {
        System.out.println(name + " is eating.");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Child class extending a single parent class
class SingleDog extends SingleAnimal {
    void bark() {
        System.out.println(name + " barks: Woof! Woof!");
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        SingleDog dog = new SingleDog();
        dog.name = "Bruno";

        // Inherited from SingleAnimal
        dog.eat();
        dog.sleep();
        // Defined in SingleDog
        dog.bark();
    }
}
