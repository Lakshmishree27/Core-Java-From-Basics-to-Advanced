/*
 * Topic       : Packages and Access Modifiers
 * Program     : ProtectedAccessDemo.java
 * Objective   : Demonstrate accessing protected fields and methods from another
 *               package through inheritance (extends).
 * Compile     : javac -d bin com/corejava/demo/CreatingPackagesDemo.java com/corejava/access/ProtectedAccessDemo.java
 * Run         : java -cp bin com.corejava.access.ProtectedAccessDemo
 * Sample Output:
 * === Protected Access Modifier Demo ===
 * Accessing protected field via subclass   : Protected Core Java Module
 * Protected Method    : Accessing protected member safely from subclass or same package.
 * Updated protected field in subclass      : Updated By Child Class
 * Public method still accessible           : Hello from a PUBLIC method in com.corejava.demo!
 * Note: A plain CreatingPackagesDemo reference cannot access protected members here.
 */

package com.corejava.access;

import com.corejava.demo.CreatingPackagesDemo;

/**
 * Because ProtectedAccessDemo extends CreatingPackagesDemo, it can access
 * protected members even though it lives in a different package.
 */
public class ProtectedAccessDemo extends CreatingPackagesDemo {

    public void demonstrateProtectedAccess() {
        // Accessing inherited protected field directly inside the subclass
        System.out.println("Accessing protected field via subclass   : " + protectedLabel);

        // Calling inherited protected method
        showProtectedNote();

        // Modifying inherited protected field inside the subclass
        protectedLabel = "Updated By Child Class";
        System.out.println("Updated protected field in subclass      : " + protectedLabel);

        // Public members remain accessible as well
        System.out.println("Public method still accessible           : " + getPublicGreeting());

        // IMPORTANT RULE: Accessing via a parent-type reference in another package fails!
        // CreatingPackagesDemo parentRef = new CreatingPackagesDemo();
        // System.out.println(parentRef.protectedLabel); // Compile-time error!
        System.out.println("Note: A plain CreatingPackagesDemo reference cannot access protected members here.");
    }

    public static void main(String[] args) {
        System.out.println("=== Protected Access Modifier Demo ===");
        ProtectedAccessDemo child = new ProtectedAccessDemo();
        child.demonstrateProtectedAccess();
    }
}
