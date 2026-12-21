/*
 * Topic         : Object-Oriented Programming
 * Program       : AbstractionOverviewDemo.java
 * Objective     : Illustrate the concept of abstraction: hiding complex internal steps
 *                 and exposing only the essential actions to the caller.
 * Compile       : javac AbstractionOverviewDemo.java
 * Run           : java AbstractionOverviewDemo
 * Sample Output :
 * Turning on Coffee Maker...
 * Brewing Espresso (internal steps hidden from user).
 * Your Espresso is ready!
 *
 * Turning on Coffee Maker...
 * Brewing Latte (internal steps hidden from user).
 * Your Latte is ready!
 */

// Abstract contract exposing only what a CoffeeMaker does, not how it works internally
abstract class OverviewCoffeeMaker {
    void turnOn() {
        System.out.println("Turning on Coffee Maker...");
    }

    // Subclasses decide how the coffee is brewed
    abstract void brew();

    void makeCoffee() {
        turnOn();
        brew();
    }
}

class OverviewEspressoMaker extends OverviewCoffeeMaker {
    @Override
    void brew() {
        System.out.println("Brewing Espresso (internal steps hidden from user).");
        System.out.println("Your Espresso is ready!");
    }
}

class OverviewLatteMaker extends OverviewCoffeeMaker {
    @Override
    void brew() {
        System.out.println("Brewing Latte (internal steps hidden from user).");
        System.out.println("Your Latte is ready!");
    }
}

public class AbstractionOverviewDemo {
    public static void main(String[] args) {
        OverviewCoffeeMaker espresso = new OverviewEspressoMaker();
        espresso.makeCoffee();

        System.out.println();

        OverviewCoffeeMaker latte = new OverviewLatteMaker();
        latte.makeCoffee();
    }
}
