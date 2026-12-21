/*
 * Topic         : 01_Java_Basics
 * Program       : DataTypesDemo.java
 * Objective     : Show all 8 primitive data types with their sizes/ranges and common non-primitive types.
 * Compile       : javac DataTypesDemo.java
 * Run           : java DataTypesDemo
 * Sample Output :
 * === Primitive Data Types ===
 * byte    : 100 (Size: 1 byte, Range: -128 to 127)
 * short   : 20000 (Size: 2 bytes, Range: -32768 to 32767)
 * int     : 100000 (Size: 4 bytes, Range: -2147483648 to 2147483647)
 * long    : 9000000000 (Size: 8 bytes, Range: -9223372036854775808 to 9223372036854775807)
 * float   : 3.14 (Size: 4 bytes)
 * double  : 3.1415926535 (Size: 8 bytes)
 * char    : A (Size: 2 bytes, Unicode: 0 to 65535)
 * boolean : true (Values: true or false)
 *
 * === Non-Primitive Data Types ===
 * String  : Core Java Programming
 * Array   : First element = 10, Length = 3
 */

public class DataTypesDemo {

    public static void main(String[] args) {
        // Primitive integer types
        byte byteVal = 100;
        short shortVal = 20000;
        int intVal = 100000;
        long longVal = 9000000000L; // 'L' suffix marks a long literal

        // Primitive floating-point types
        float floatVal = 3.14f;     // 'f' suffix marks a float literal
        double doubleVal = 3.1415926535;

        // Character and boolean types
        char charVal = 'A';
        boolean boolVal = true;

        System.out.println("=== Primitive Data Types ===");
        System.out.println("byte    : " + byteVal + " (Size: " + Byte.BYTES + " byte, Range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE + ")");
        System.out.println("short   : " + shortVal + " (Size: " + Short.BYTES + " bytes, Range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE + ")");
        System.out.println("int     : " + intVal + " (Size: " + Integer.BYTES + " bytes, Range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE + ")");
        System.out.println("long    : " + longVal + " (Size: " + Long.BYTES + " bytes, Range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE + ")");
        System.out.println("float   : " + floatVal + " (Size: " + Float.BYTES + " bytes)");
        System.out.println("double  : " + doubleVal + " (Size: " + Double.BYTES + " bytes)");
        System.out.println("char    : " + charVal + " (Size: " + Character.BYTES + " bytes, Unicode: " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE + ")");
        System.out.println("boolean : " + boolVal + " (Values: true or false)");

        // Non-primitive (reference) types hold references to objects
        String message = "Core Java Programming";
        int[] numbers = {10, 20, 30};

        System.out.println();
        System.out.println("=== Non-Primitive Data Types ===");
        System.out.println("String  : " + message);
        System.out.println("Array   : First element = " + numbers[0] + ", Length = " + numbers.length);
    }
}
