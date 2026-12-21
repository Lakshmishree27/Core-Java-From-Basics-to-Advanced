/*
 * Topic      : Java 8 Features
 * Program    : OptionalDemo.java
 * Objective  : Demonstrate java.util.Optional to handle potentially absent values safely
 *              using of(), ofNullable(), empty(), isPresent(), ifPresent(), orElse(),
 *              orElseGet(), and map().
 * Compile    : javac OptionalDemo.java
 * Run        : java OptionalDemo
 * Sample Output:
 * === Optional<T> Demo ===
 * Optional.of('Java') isPresent : true
 * Optional.ofNullable(null)     : Optional.empty
 * Optional.empty() isPresent    : false
 * ifPresent output              : Found value: Java
 * orElse fallback               : Default Name
 * orElseGet fallback            : Computed Guest
 * map() uppercase length        : 4
 */

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        System.out.println("=== Optional<T> Demo ===");

        // 1. Optional.of() - value MUST be non-null (throws NullPointerException if null)
        Optional<String> presentOpt = Optional.of("Java");
        System.out.println("Optional.of('Java') isPresent : " + presentOpt.isPresent());

        // 2. Optional.ofNullable() - safely wraps null into Optional.empty()
        String maybeNull = null;
        Optional<String> nullableOpt = Optional.ofNullable(maybeNull);
        System.out.println("Optional.ofNullable(null)     : " + nullableOpt);

        // 3. Optional.empty() - explicitly represents no value
        Optional<String> emptyOpt = Optional.empty();
        System.out.println("Optional.empty() isPresent    : " + emptyOpt.isPresent());

        // 4. ifPresent() - runs Consumer only when value is present
        presentOpt.ifPresent(val -> System.out.println("ifPresent output              : Found value: " + val));

        // 5. orElse() - returns fallback value when empty
        System.out.println("orElse fallback               : " + nullableOpt.orElse("Default Name"));

        // 6. orElseGet() - lazily invokes Supplier only when empty
        System.out.println("orElseGet fallback            : " + emptyOpt.orElseGet(() -> "Computed Guest"));

        // 7. map() - transforms the inner value if present
        Optional<Integer> lengthOpt = presentOpt.map(String::toUpperCase).map(String::length);
        System.out.println("map() uppercase length        : " + lengthOpt.orElse(0));
    }
}
