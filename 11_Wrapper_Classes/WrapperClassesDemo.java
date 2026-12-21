/*
 * Topic       : Wrapper Classes
 * Program     : WrapperClassesDemo.java
 * Objective   : Demonstrate all 8 Java wrapper classes corresponding to the
 *               8 primitive types, plus useful constants and utility methods.
 * Compile     : javac WrapperClassesDemo.java
 * Run         : java WrapperClassesDemo
 * Sample Output:
 * === All 8 Java Wrapper Classes Demo ===
 * Byte      : 10 (MIN=-128, MAX=127)
 * Short     : 300 (MIN=-32768, MAX=32767)
 * Integer   : 100000 (MIN=-2147483648, MAX=2147483647)
 * Long      : 9000000000 (MAX=9223372036854775807)
 * Float     : 12.5 (MAX=3.4028235E38)
 * Double    : 99.99 (isNaN=false, isInfinite=false)
 * Character : A (isLetter=true, isDigit=false, lower=a)
 * Boolean   : true (logicalAnd with false=false)
 * --- Useful Integer Methods ---
 * Binary of 25 : 11001
 * Hex of 255   : ff
 * compare(10, 20) : -1
 */

public class WrapperClassesDemo {

    public static void main(String[] args) {
        System.out.println("=== All 8 Java Wrapper Classes Demo ===");

        // Using valueOf() (preferred over deprecated constructors)
        Byte byteObj = Byte.valueOf((byte) 10);
        Short shortObj = Short.valueOf((short) 300);
        Integer intObj = Integer.valueOf(100000);
        Long longObj = Long.valueOf(9000000000L);
        Float floatObj = Float.valueOf(12.5f);
        Double doubleObj = Double.valueOf(99.99);
        Character charObj = Character.valueOf('A');
        Boolean boolObj = Boolean.valueOf(true);

        System.out.println("Byte      : " + byteObj + " (MIN=" + Byte.MIN_VALUE + ", MAX=" + Byte.MAX_VALUE + ")");
        System.out.println("Short     : " + shortObj + " (MIN=" + Short.MIN_VALUE + ", MAX=" + Short.MAX_VALUE + ")");
        System.out.println("Integer   : " + intObj + " (MIN=" + Integer.MIN_VALUE + ", MAX=" + Integer.MAX_VALUE + ")");
        System.out.println("Long      : " + longObj + " (MAX=" + Long.MAX_VALUE + ")");
        System.out.println("Float     : " + floatObj + " (MAX=" + Float.MAX_VALUE + ")");
        System.out.println("Double    : " + doubleObj + " (isNaN=" + doubleObj.isNaN() + ", isInfinite=" + doubleObj.isInfinite() + ")");
        System.out.println("Character : " + charObj + " (isLetter=" + Character.isLetter(charObj)
                + ", isDigit=" + Character.isDigit(charObj) + ", lower=" + Character.toLowerCase(charObj) + ")");
        System.out.println("Boolean   : " + boolObj + " (logicalAnd with false=" + Boolean.logicalAnd(boolObj, false) + ")");

        System.out.println("--- Useful Integer Methods ---");
        System.out.println("Binary of 25 : " + Integer.toBinaryString(25));
        System.out.println("Hex of 255   : " + Integer.toHexString(255));
        System.out.println("compare(10, 20) : " + Integer.compare(10, 20));
    }
}
