/*
 * Topic       : Packages and Access Modifiers
 * Program     : ImportingPackagesDemo.java
 * Objective   : Demonstrate importing and using a class from another package
 *               (com.corejava.demo.CreatingPackagesDemo) inside com.corejava.app.
 * Compile     : javac -d bin com/corejava/demo/CreatingPackagesDemo.java com/corejava/app/ImportingPackagesDemo.java
 * Run         : java -cp bin com.corejava.app.ImportingPackagesDemo
 * Sample Output:
 * === Importing Class From Another Package ===
 * Greeting from imported class : Hello from a PUBLIC method in com.corejava.demo!
 * Public version field         : 1.0
 * --- Calling a public method that prints internal details ---
 * Public Message      : Hello from a PUBLIC method in com.corejava.demo!
 * Protected Label     : Protected Core Java Module
 * Protected Method    : Accessing protected member safely from subclass or same package.
 * Default Info        : Default (package-private) data visible only inside com.corejava.demo
 * Private Secret Code : 9876
 * Public Version      : 1.0
 * Note: protected, default, and private members cannot be accessed directly here.
 */

package com.corejava.app;

// Importing the class from a different package
import com.corejava.demo.CreatingPackagesDemo;

public class ImportingPackagesDemo {

    public static void main(String[] args) {
        System.out.println("=== Importing Class From Another Package ===");

        // Create an instance of the imported class
        CreatingPackagesDemo demo = new CreatingPackagesDemo();

        // Public method and field are accessible across packages
        System.out.println("Greeting from imported class : " + demo.getPublicGreeting());
        System.out.println("Public version field         : " + demo.publicVersion);

        // We can invoke a public method that internally uses restricted members
        System.out.println("--- Calling a public method that prints internal details ---");
        demo.displayAllMembersInsideClass();

        // The following lines would cause compile-time errors if uncommented:
        // System.out.println(demo.protectedLabel);     // Error: protected access
        // demo.showDefaultNote();                      // Error: default (package-private) access
        // System.out.println(demo.privateSecretCode);  // Error: private access
        System.out.println("Note: protected, default, and private members cannot be accessed directly here.");
    }
}
