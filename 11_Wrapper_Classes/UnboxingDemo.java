/*
 * Topic       : Wrapper Classes
 * Program     : Unboxing
 * Objective   : Demonstrate automatic conversion of wrapper class objects into
 *               primitive types (unboxing) and safely guarding against null values.
 *
 * Compile     : javac UnboxingDemo.java
 * Run         : java UnboxingDemo
 *
 * Sample Output:
 * Integer object value : 42
 * Unboxed int value    : 42
 * Double object value  : 99.75
 * Unboxed double value : 99.75
 * Boolean object value : true
 * Unboxed boolean      : true
 * Sum after unboxing   : 30
 * Caught NullPointerException while unboxing null Integer!
 */

import java.util.ArrayList;
import java.util.List;

public class UnboxingDemo {
    public static void main(String[] args) {
        // Explicit wrapper objects
        Integer boxedInt = Integer.valueOf(42);
        Double boxedDouble = Double.valueOf(99.75);
        Boolean boxedBoolean = Boolean.valueOf(true);

        // Automatic unboxing: Java calls intValue(), doubleValue(), booleanValue() behind the scenes
        int primitiveInt = boxedInt;
        double primitiveDouble = boxedDouble;
        boolean primitiveBoolean = boxedBoolean;

        System.out.println("Integer object value : " + boxedInt);
        System.out.println("Unboxed int value    : " + primitiveInt);
        System.out.println("Double object value  : " + boxedDouble);
        System.out.println("Unboxed double value : " + primitiveDouble);
        System.out.println("Boolean object value : " + boxedBoolean);
        System.out.println("Unboxed boolean      : " + primitiveBoolean);

        // Unboxing during arithmetic with values retrieved from a collection
        List<Integer> numbers = new ArrayList<Integer>();
        numbers.add(10); // Autoboxing
        numbers.add(20); // Autoboxing
        int sum = numbers.get(0) + numbers.get(1); // Unboxing before addition
        System.out.println("Sum after unboxing   : " + sum);

        // Warning: Unboxing a null wrapper reference throws NullPointerException
        Integer nullNumber = null;
        try {
            int riskyValue = nullNumber; // Calls nullNumber.intValue() -> throws NPE
            System.out.println("Value: " + riskyValue);
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException while unboxing null Integer!");
        }
    }
}
