/*
 * Topic         : Object-Oriented Programming
 * Program       : ThisKeywordDemo.java
 * Objective     : Demonstrate three key uses of 'this': resolving variable shadowing,
 *                 constructor chaining with this(), and returning 'this' for fluent APIs.
 * Compile       : javac ThisKeywordDemo.java
 * Run           : java ThisKeywordDemo
 * Sample Output :
 * Builder state -> Brand: Dell | RAM: 16 GB | Storage: 512 GB
 * Custom state  -> Brand: Lenovo | RAM: 32 GB | Storage: 1024 GB
 */

class ThisLaptop {
    String brand;
    int ramGb;
    int storageGb;

    // Default constructor delegates to the 3-arg constructor using this()
    ThisLaptop() {
        this("Dell", 16, 512); // Must be the very first statement in the constructor
    }

    // Resolves shadowing: 'this.field' refers to instance variable; bare name is parameter
    ThisLaptop(String brand, int ramGb, int storageGb) {
        this.brand = brand;
        this.ramGb = ramGb;
        this.storageGb = storageGb;
    }

    // Returning 'this' enables fluent method chaining
    ThisLaptop setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    ThisLaptop setRamGb(int ramGb) {
        this.ramGb = ramGb;
        return this;
    }

    ThisLaptop setStorageGb(int storageGb) {
        this.storageGb = storageGb;
        return this;
    }

    void printSpec(String label) {
        System.out.println(label + " -> Brand: " + brand + " | RAM: " + ramGb
                + " GB | Storage: " + storageGb + " GB");
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        ThisLaptop laptop = new ThisLaptop();
        laptop.printSpec("Builder state");

        // Chained calls work because each setter returns 'this'
        laptop.setBrand("Lenovo").setRamGb(32).setStorageGb(1024);
        laptop.printSpec("Custom state ");
    }
}
