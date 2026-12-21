/*
 * Topic       : Packages and Access Modifiers
 * Program     : CreatingPackagesDemo.java
 * Objective   : Demonstrate creating a custom Java package (com.corejava.demo)
 *               and defining public, protected, default (package-private), and
 *               private members for use across access modifier demos.
 * Compile     : javac -d bin com/corejava/demo/CreatingPackagesDemo.java
 * Run         : java -cp bin com.corejava.demo.CreatingPackagesDemo
 * Sample Output:
 * === Creating Packages Demo (com.corejava.demo) ===
 * Public Message      : Hello from a PUBLIC method in com.corejava.demo!
 * Protected Label     : Protected Core Java Module
 * Protected Method    : Accessing protected member safely from subclass or same package.
 * Default Info        : Default (package-private) data visible only inside com.corejava.demo
 * Private Secret Code : 9876
 * Public Version      : 1.0
 */

package com.corejava.demo;

/**
 * Public class inside com.corejava.demo showcasing all four access levels.
 */
public class CreatingPackagesDemo {

    // Public: accessible from any class in any package
    public String publicVersion = "1.0";

    // Protected: accessible in same package AND subclasses in other packages
    protected String protectedLabel = "Protected Core Java Module";

    // Default (package-private): accessible only inside com.corejava.demo
    String defaultInfo = "Default (package-private) data visible only inside com.corejava.demo";

    // Private: accessible only inside CreatingPackagesDemo itself
    private int privateSecretCode = 9876;

    // Public method callable from anywhere
    public String getPublicGreeting() {
        return "Hello from a PUBLIC method in com.corejava.demo!";
    }

    // Protected method callable inside package or by subclasses
    protected void showProtectedNote() {
        System.out.println("Protected Method    : Accessing protected member safely from subclass or same package.");
    }

    // Default (package-private) method callable only inside com.corejava.demo
    void showDefaultNote() {
        System.out.println("Default Info        : " + defaultInfo);
    }

    // Public helper exposing all four access levels from inside the owning class
    public void displayAllMembersInsideClass() {
        System.out.println("Public Message      : " + getPublicGreeting());
        System.out.println("Protected Label     : " + protectedLabel);
        showProtectedNote();
        showDefaultNote();
        System.out.println("Private Secret Code : " + privateSecretCode);
        System.out.println("Public Version      : " + publicVersion);
    }

    public static void main(String[] args) {
        System.out.println("=== Creating Packages Demo (com.corejava.demo) ===");
        CreatingPackagesDemo demo = new CreatingPackagesDemo();
        demo.displayAllMembersInsideClass();
    }
}
