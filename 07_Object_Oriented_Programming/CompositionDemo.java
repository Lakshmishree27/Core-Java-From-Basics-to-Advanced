/*
 * Topic         : Object-Oriented Programming
 * Program       : CompositionDemo.java
 * Objective     : Demonstrate Composition (strong HAS-A / part-of relationship) where
 *                 a Car creates and exclusively owns its Engine inside its constructor.
 * Compile       : javac CompositionDemo.java
 * Run           : java CompositionDemo
 * Sample Output :
 * Starting car: Sedan X1
 * Engine [2.0L Turbo] ignited.
 * Sedan X1 is now driving.
 * Stopping car: Sedan X1
 * Engine [2.0L Turbo] shut down.
 */

class CompEngine {
    private String spec;

    CompEngine(String spec) {
        this.spec = spec;
    }

    void ignite() {
        System.out.println("Engine [" + spec + "] ignited.");
    }

    void shutDown() {
        System.out.println("Engine [" + spec + "] shut down.");
    }
}

class CompCar {
    private String model;
    // Strong HAS-A: Engine is private, created inside CompCar, and never exposed outside
    private final CompEngine engine;

    CompCar(String model, String engineSpec) {
        this.model = model;
        // Lifecycle of CompEngine is tied directly to CompCar
        this.engine = new CompEngine(engineSpec);
    }

    void start() {
        System.out.println("Starting car: " + model);
        engine.ignite();
        System.out.println(model + " is now driving.");
    }

    void stop() {
        System.out.println("Stopping car: " + model);
        engine.shutDown();
    }
}

public class CompositionDemo {
    public static void main(String[] args) {
        CompCar car = new CompCar("Sedan X1", "2.0L Turbo");
        car.start();
        car.stop();
    }
}
