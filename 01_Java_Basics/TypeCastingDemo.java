/*
 * Topic         : 01_Java_Basics
 * Program       : TypeCastingDemo.java
 * Objective     : Demonstrate widening (implicit) and narrowing (explicit) type casting in Java.
 * Compile       : javac TypeCastingDemo.java
 * Run           : java TypeCastingDemo
 * Sample Output :
 * === Widening Casting (Implicit) ===
 * int value     : 50
 * long value    : 50
 * double value  : 50.0
 *
 * === Narrowing Casting (Explicit) ===
 * double value  : 99.78
 * int value     : 99
 * int 130 to byte (overflow): -126
 * char 'A' to int (ASCII)   : 65
 * int 66 to char            : B
 */

public class TypeCastingDemo {

    public static void main(String[] args) {
        // Widening casting: smaller type to larger type happens automatically (no data loss).
        int smallInt = 50;
        long widerLong = smallInt;
        double widerDouble = widerLong;

        System.out.println("=== Widening Casting (Implicit) ===");
        System.out.println("int value     : " + smallInt);
        System.out.println("long value    : " + widerLong);
        System.out.println("double value  : " + widerDouble);

        // Narrowing casting: larger type to smaller type requires an explicit cast (possible data loss).
        double originalDouble = 99.78;
        int narrowedInt = (int) originalDouble; // Fractional part .78 is truncated

        // Overflow example: 130 exceeds byte max value (127), so it wraps around.
        int largeInt = 130;
        byte overflowByte = (byte) largeInt;

        // Converting between char and int using ASCII/Unicode codes.
        char letterA = 'A';
        int asciiOfA = letterA;
        char letterFromCode = (char) 66;

        System.out.println();
        System.out.println("=== Narrowing Casting (Explicit) ===");
        System.out.println("double value  : " + originalDouble);
        System.out.println("int value     : " + narrowedInt);
        System.out.println("int 130 to byte (overflow): " + overflowByte);
        System.out.println("char 'A' to int (ASCII)   : " + asciiOfA);
        System.out.println("int 66 to char            : " + letterFromCode);
    }
}
