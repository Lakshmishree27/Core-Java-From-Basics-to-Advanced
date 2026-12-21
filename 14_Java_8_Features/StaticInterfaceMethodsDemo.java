/*
 * Topic      : Java 8 Features
 * Program    : StaticInterfaceMethodsDemo.java
 * Objective  : Show how to define and call static utility methods inside Java 8 interfaces.
 *              Static interface methods belong strictly to the interface and are NOT inherited.
 * Compile    : javac StaticInterfaceMethodsDemo.java
 * Run        : java StaticInterfaceMethodsDemo
 * Sample Output:
 * === Static Interface Methods Demo ===
 * Is 'hello' blank?  : false
 * Is '   ' blank?    : true
 * Formatted currency : $199.99
 * Receipt total      : $199.99
 */

interface SimFormatUtils {
    // Abstract method implemented by classes
    void printReceipt(double amount);

    // Static utility method belonging ONLY to SimFormatUtils
    static boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    static String formatCurrency(double amount) {
        return String.format("$%.2f", amount);
    }
}

class SimStoreReceipt implements SimFormatUtils {
    @Override
    public void printReceipt(double amount) {
        // Must call via interface name, NOT this.formatCurrency()
        System.out.println("Receipt total      : " + SimFormatUtils.formatCurrency(amount));
    }
}

public class StaticInterfaceMethodsDemo {
    public static void main(String[] args) {
        System.out.println("=== Static Interface Methods Demo ===");

        // Call static interface methods directly on the interface name
        System.out.println("Is 'hello' blank?  : " + SimFormatUtils.isBlank("hello"));
        System.out.println("Is '   ' blank?    : " + SimFormatUtils.isBlank("   "));
        System.out.println("Formatted currency : " + SimFormatUtils.formatCurrency(199.99));

        SimStoreReceipt receipt = new SimStoreReceipt();
        receipt.printReceipt(199.99);
    }
}
