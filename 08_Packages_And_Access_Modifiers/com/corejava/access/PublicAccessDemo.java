/*
 * Topic       : Packages and Access Modifiers
 * Program     : PublicAccessDemo.java
 * Objective   : Demonstrate that public classes, fields, and methods can be
 *               accessed freely from any other package.
 * Compile     : javac -d bin com/corejava/demo/CreatingPackagesDemo.java com/corejava/access/PublicAccessDemo.java
 * Run         : java -cp bin com.corejava.access.PublicAccessDemo
 * Sample Output:
 * === Public Access Modifier Demo ===
 * Package of target class : com.corejava.demo
 * Package of caller class : com.corejava.access
 * Public greeting         : Hello from a PUBLIC method in com.corejava.demo!
 * Public version (before) : 1.0
 * Public version (after)  : 2.0
 */

package com.corejava.access;

import com.corejava.demo.CreatingPackagesDemo;

public class PublicAccessDemo {

    public static void main(String[] args) {
        System.out.println("=== Public Access Modifier Demo ===");

        // CreatingPackagesDemo is declared public, so it is visible across packages
        CreatingPackagesDemo demo = new CreatingPackagesDemo();

        System.out.println("Package of target class : com.corejava.demo");
        System.out.println("Package of caller class : com.corejava.access");

        // Accessing public method
        System.out.println("Public greeting         : " + demo.getPublicGreeting());

        // Reading and updating a public field from another package
        System.out.println("Public version (before) : " + demo.publicVersion);
        demo.publicVersion = "2.0";
        System.out.println("Public version (after)  : " + demo.publicVersion);
    }
}
