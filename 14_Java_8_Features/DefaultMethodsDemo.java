/*
 * Topic      : Java 8 Features
 * Program    : DefaultMethodsDemo.java
 * Objective  : Demonstrate interface default methods introduced in Java 8 and show how
 *              a class resolves the diamond problem when two interfaces define the same default method.
 * Compile    : javac DefaultMethodsDemo.java
 * Run        : java DefaultMethodsDemo
 * Sample Output:
 * === Interface Default Methods & Diamond Resolution ===
 * [Phone] Calling 555-0100
 * [Camera] Taking a high-resolution photo.
 * [SmartPhone] Combining Camera and Phone startup:
 * [Camera] Device ready.
 * [Phone] Device ready.
 * [SmartPhone] All modules initialized.
 */

interface DmCamera {
    void takePhoto();

    // Default method with body
    default void boot() {
        System.out.println("[Camera] Device ready.");
    }
}

interface DmPhone {
    void makeCall(String number);

    // Same default method signature creates a conflict if a class implements both
    default void boot() {
        System.out.println("[Phone] Device ready.");
    }
}

// Implementing both interfaces forces the class to override boot() to resolve the ambiguity
class DmSmartPhone implements DmCamera, DmPhone {
    @Override
    public void makeCall(String number) {
        System.out.println("[Phone] Calling " + number);
    }

    @Override
    public void takePhoto() {
        System.out.println("[Camera] Taking a high-resolution photo.");
    }

    @Override
    public void boot() {
        System.out.println("[SmartPhone] Combining Camera and Phone startup:");
        // Explicitly invoke either or both parent interface defaults using InterfaceName.super
        DmCamera.super.boot();
        DmPhone.super.boot();
        System.out.println("[SmartPhone] All modules initialized.");
    }
}

public class DefaultMethodsDemo {
    public static void main(String[] args) {
        System.out.println("=== Interface Default Methods & Diamond Resolution ===");

        DmSmartPhone phone = new DmSmartPhone();
        phone.makeCall("555-0100");
        phone.takePhoto();
        phone.boot();
    }
}
