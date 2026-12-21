/*
 * Topic       : Packages and Access Modifiers
 * Program     : DefaultAccessDemo.java
 * Objective   : Demonstrate default (package-private) access modifier where a
 *               class and its members have no modifier keyword and are visible
 *               only within the same package (com.corejava.access).
 * Compile     : javac -d bin com/corejava/access/DefaultAccessDemo.java
 * Run         : java -cp bin com.corejava.access.DefaultAccessDemo
 * Sample Output:
 * === Default (Package-Private) Access Demo ===
 * Package-private course : Core Java Essentials
 * Package-private hours  : 40
 * Displaying details from package-private helper inside com.corejava.access.
 * Note: Package-private classes and members are hidden from classes in other packages.
 */

package com.corejava.access;

// No access modifier means default (package-private).
// This class is visible ONLY to classes inside package com.corejava.access.
// Classes in com.corejava.app or com.corejava.demo cannot import or use it.
class PackageCourseInfo {

    // Package-private fields
    String courseTitle = "Core Java Essentials";
    int durationHours = 40;

    // Package-private method
    void displayCourse() {
        System.out.println("Package-private course : " + courseTitle);
        System.out.println("Package-private hours  : " + durationHours);
        System.out.println("Displaying details from package-private helper inside com.corejava.access.");
    }
}

public class DefaultAccessDemo {

    public static void main(String[] args) {
        System.out.println("=== Default (Package-Private) Access Demo ===");

        // Accessible freely because both classes belong to com.corejava.access
        PackageCourseInfo info = new PackageCourseInfo();
        info.displayCourse();

        // Trying to access default members of com.corejava.demo.CreatingPackagesDemo
        // from com.corejava.access would cause a compile-time error.
        System.out.println("Note: Package-private classes and members are hidden from classes in other packages.");
    }
}
