/*
 * Topic      : Advanced Java Concepts
 * Program    : AnonymousInnerClassesDemo.java
 * Objective  : Show how to create anonymous inner classes both by extending a class
 *              and by implementing an interface inline.
 * Compile    : javac AnonymousInnerClassesDemo.java
 * Run        : java AnonymousInnerClassesDemo
 * Sample Output:
 * === Anonymous Inner Classes Demo ===
 * Standard speaker : Speaking normally.
 * Whisper speaker  : Speaking very quietly...
 * Alert sent       : Backup completed successfully!
 */

// Base class to override via anonymous subclass
class AicSpeaker {
    public void speak() {
        System.out.println("Standard speaker : Speaking normally.");
    }
}

// Interface to implement via anonymous class
interface AicNotifier {
    void send(String message);
}

public class AnonymousInnerClassesDemo {
    public static void main(String[] args) {
        System.out.println("=== Anonymous Inner Classes Demo ===");

        AicSpeaker normalSpeaker = new AicSpeaker();
        normalSpeaker.speak();

        // 1. Anonymous inner class extending a concrete class
        AicSpeaker whisperSpeaker = new AicSpeaker() {
            @Override
            public void speak() {
                System.out.println("Whisper speaker  : Speaking very quietly...");
            }
        };
        whisperSpeaker.speak();

        // 2. Anonymous inner class implementing an interface
        AicNotifier emailNotifier = new AicNotifier() {
            @Override
            public void send(String message) {
                System.out.println("Alert sent       : " + message);
            }
        };
        emailNotifier.send("Backup completed successfully!");
    }
}
