/*
 * Topic         : Object-Oriented Programming
 * Program       : InterfacesDemo.java
 * Objective     : Demonstrate defining and implementing an interface, including
 *                 abstract methods, constants, and a Java 8 default method.
 * Compile       : javac InterfacesDemo.java
 * Run           : java InterfacesDemo
 * Sample Output :
 * System Check: Device is ready (max volume 100).
 * Radio turned ON.
 * Playing music on FM 98.3
 * Radio turned OFF.
 *
 * System Check: Device is ready (max volume 100).
 * Smart TV turned ON.
 * Playing movie on 4K HDMI
 * Smart TV turned OFF.
 */

interface DemoPlayable {
    // Fields in an interface are implicitly public, static, and final
    int MAX_VOLUME = 100;

    // Abstract methods (implicitly public and abstract)
    void turnOn();
    void play();
    void turnOff();

    // Default method (introduced in Java 8) provides a reusable body
    default void systemCheck() {
        System.out.println("System Check: Device is ready (max volume " + MAX_VOLUME + ").");
    }
}

class DemoRadio implements DemoPlayable {
    @Override
    public void turnOn() {
        System.out.println("Radio turned ON.");
    }

    @Override
    public void play() {
        System.out.println("Playing music on FM 98.3");
    }

    @Override
    public void turnOff() {
        System.out.println("Radio turned OFF.");
    }
}

class DemoSmartTv implements DemoPlayable {
    @Override
    public void turnOn() {
        System.out.println("Smart TV turned ON.");
    }

    @Override
    public void play() {
        System.out.println("Playing movie on 4K HDMI");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart TV turned OFF.");
    }
}

public class InterfacesDemo {
    public static void main(String[] args) {
        DemoPlayable[] devices = {new DemoRadio(), new DemoSmartTv()};
        for (int i = 0; i < devices.length; i++) {
            devices[i].systemCheck();
            devices[i].turnOn();
            devices[i].play();
            devices[i].turnOff();
            if (i < devices.length - 1) {
                System.out.println();
            }
        }
    }
}
