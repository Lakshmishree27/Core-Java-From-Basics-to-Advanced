/*
 * Topic      : Java 8 Features
 * Program    : FunctionalInterfacesDemo.java
 * Objective  : Show how to define custom @FunctionalInterface types (single abstract method)
 *              that can also include default and static helper methods.
 * Compile    : javac FunctionalInterfacesDemo.java
 * Run        : java FunctionalInterfacesDemo
 * Sample Output:
 * === Custom Functional Interface Demo ===
 * Original price      : 100.0
 * 10% Seasonal Offer  : 90.0
 * Flat $15 Coupon     : 85.0
 * Discounted (min $0) : 0.0
 * Policy              : Only one discount applies per order.
 */

// @FunctionalInterface enforces at compile time that there is exactly one abstract method
@FunctionalInterface
interface FiDiscountCalculator {
    double apply(double originalPrice);

    // Default methods do NOT break the functional interface rule
    default double applySafely(double originalPrice) {
        return Math.max(0.0, apply(originalPrice));
    }

    // Static utility methods are also allowed
    static String policy() {
        return "Only one discount applies per order.";
    }
}

public class FunctionalInterfacesDemo {
    // Method accepting the custom functional interface as behavior parameter
    private static double checkout(double price, FiDiscountCalculator calculator) {
        return calculator.applySafely(price);
    }

    public static void main(String[] args) {
        System.out.println("=== Custom Functional Interface Demo ===");

        double price = 100.0;
        System.out.println("Original price      : " + price);

        // Implementing via lambda expressions
        FiDiscountCalculator seasonalDiscount = p -> p * 0.90;
        FiDiscountCalculator flatCoupon = p -> p - 15.0;
        FiDiscountCalculator hugeCoupon = p -> p - 250.0;

        System.out.println("10% Seasonal Offer  : " + checkout(price, seasonalDiscount));
        System.out.println("Flat $15 Coupon     : " + checkout(price, flatCoupon));
        System.out.println("Discounted (min $0) : " + checkout(price, hugeCoupon));
        System.out.println("Policy              : " + FiDiscountCalculator.policy());
    }
}
