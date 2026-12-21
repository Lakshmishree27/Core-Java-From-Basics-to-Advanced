/*
 * Topic      : Java 8 Features
 * Program    : PredicateDemo.java
 * Objective  : Demonstrate java.util.function.Predicate using test(), and(), or(), and negate().
 * Compile    : javac PredicateDemo.java
 * Run        : java PredicateDemo
 * Sample Output:
 * === Predicate<T> Functional Interface Demo ===
 * Is 24 even?              : true
 * Is 17 even?              : false
 * Even AND > 20 (24)       : true
 * Even AND > 20 (12)       : false
 * Even OR > 20 (25)        : true
 * NOT even (17)            : true
 * Numbers (even & > 20)    : [24, 30, 42]
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        System.out.println("=== Predicate<T> Functional Interface Demo ===");

        // Define basic predicates
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> greaterThan20 = n -> n > 20;

        // 1. test()
        System.out.println("Is 24 even?              : " + isEven.test(24));
        System.out.println("Is 17 even?              : " + isEven.test(17));

        // 2. and() - combines two predicates with logical AND
        Predicate<Integer> evenAndLarge = isEven.and(greaterThan20);
        System.out.println("Even AND > 20 (24)       : " + evenAndLarge.test(24));
        System.out.println("Even AND > 20 (12)       : " + evenAndLarge.test(12));

        // 3. or() - combines two predicates with logical OR
        Predicate<Integer> evenOrLarge = isEven.or(greaterThan20);
        System.out.println("Even OR > 20 (25)        : " + evenOrLarge.test(25));

        // 4. negate() - inverts a predicate result
        Predicate<Integer> isOdd = isEven.negate();
        System.out.println("NOT even (17)            : " + isOdd.test(17));

        // Practical usage: filter a list with a composed Predicate
        List<Integer> numbers = Arrays.asList(10, 15, 24, 25, 30, 33, 42);
        List<Integer> matched = new ArrayList<Integer>();
        for (Integer num : numbers) {
            if (evenAndLarge.test(num)) {
                matched.add(num);
            }
        }
        System.out.println("Numbers (even & > 20)    : " + matched);
    }
}
