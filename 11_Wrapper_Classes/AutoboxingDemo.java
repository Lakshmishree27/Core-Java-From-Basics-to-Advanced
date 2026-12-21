/*
 * Topic       : Wrapper Classes
 * Program     : AutoboxingDemo.java
 * Objective   : Demonstrate autoboxing (automatic conversion of primitive types
 *               into their corresponding wrapper objects), especially when
 *               storing values in Java Collections.
 * Compile     : javac AutoboxingDemo.java
 * Run         : java AutoboxingDemo
 * Sample Output:
 * === Autoboxing Demo ===
 * Primitive int       : 42
 * Autoboxed Integer   : 42 (type: java.lang.Integer)
 * Autoboxed Double    : 3.14 (type: java.lang.Double)
 * Autoboxed Character : J (type: java.lang.Character)
 * ArrayList<Integer>  : [10, 20, 30]
 * Note: Collections store objects only, so Java autoboxes primitives automatically.
 */

import java.util.ArrayList;
import java.util.List;

public class AutoboxingDemo {

    public static void main(String[] args) {
        System.out.println("=== Autoboxing Demo ===");

        // Compiler automatically converts primitive int -> Integer.valueOf(42)
        int primitiveNum = 42;
        Integer boxedNum = primitiveNum;

        Double boxedDouble = 3.14;     // double -> Double
        Character boxedChar = 'J';     // char -> Character

        System.out.println("Primitive int       : " + primitiveNum);
        System.out.println("Autoboxed Integer   : " + boxedNum + " (type: " + boxedNum.getClass().getName() + ")");
        System.out.println("Autoboxed Double    : " + boxedDouble + " (type: " + boxedDouble.getClass().getName() + ")");
        System.out.println("Autoboxed Character : " + boxedChar + " (type: " + boxedChar.getClass().getName() + ")");

        // Collections cannot hold primitives directly; autoboxing makes this seamless
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10); // autoboxed to Integer.valueOf(10)
        numbers.add(20);
        numbers.add(30);

        System.out.println("ArrayList<Integer>  : " + numbers);
        System.out.println("Note: Collections store objects only, so Java autoboxes primitives automatically.");
    }
}
