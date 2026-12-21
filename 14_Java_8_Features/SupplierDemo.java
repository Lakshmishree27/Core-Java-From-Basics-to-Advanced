/*
 * Topic      : Java 8 Features
 * Program    : SupplierDemo.java
 * Objective  : Demonstrate java.util.function.Supplier using get() to lazily produce
 *              values without requiring input arguments.
 * Compile    : javac SupplierDemo.java
 * Run        : java SupplierDemo
 * Sample Output:
 * === Supplier<T> Functional Interface Demo ===
 * Default config value : localhost:8080
 * Generated OTP #1     : 482913
 * Generated OTP #2     : 719044
 * Lazy fallback used   : Guest-User
 *
 * Note: Random OTP numbers will differ on each run.
 */

import java.util.Random;
import java.util.function.Supplier;

public class SupplierDemo {
    // Accepts a Supplier so the fallback is only computed if value is null
    private static String getOrDefault(String value, Supplier<String> fallbackSupplier) {
        return (value != null) ? value : fallbackSupplier.get();
    }

    public static void main(String[] args) {
        System.out.println("=== Supplier<T> Functional Interface Demo ===");

        // 1. Simple constant supplier
        Supplier<String> defaultServer = () -> "localhost:8080";
        System.out.println("Default config value : " + defaultServer.get());

        // 2. Dynamic value supplier (6-digit OTP generator)
        Random random = new Random();
        Supplier<String> otpSupplier = () -> String.valueOf(100000 + random.nextInt(900000));
        System.out.println("Generated OTP #1     : " + otpSupplier.get());
        System.out.println("Generated OTP #2     : " + otpSupplier.get());

        // 3. Lazy evaluation fallback
        String username = getOrDefault(null, () -> "Guest-User");
        System.out.println("Lazy fallback used   : " + username);
    }
}
