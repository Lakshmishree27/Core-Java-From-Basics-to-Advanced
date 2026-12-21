/*
 * Topic         : Strings
 * Program       : StringCreation.java
 * Objective     : Demonstrate different ways to create Strings in Java and explain
 *                 the String Constant Pool vs Heap memory.
 * Compile       : javac StringCreation.java
 * Run           : java StringCreation
 * Sample Output :
 * String Literal       : Hello Java
 * Using new String()   : Hello Java
 * From char array      : Java
 * From byte array      : ABCDE
 * Empty String         : "" (length: 0)
 *
 * String Pool Check:
 * s1 == s2 (literals)           : true
 * s1 == s3 (literal vs new)     : false
 * s3 == s4 (two new objects)    : false
 * s1 == s3.intern() (after intern): true
 */

public class StringCreation {
    public static void main(String[] args) {
        // 1. Using String literal (stored in the String Constant Pool)
        String literal = "Hello Java";

        // 2. Using the 'new' keyword (always creates a new object in Heap memory)
        String usingNew = new String("Hello Java");

        // 3. Creating a String from a character array
        char[] charArray = {'J', 'a', 'v', 'a'};
        String fromChars = new String(charArray);

        // 4. Creating a String from a byte array (ASCII codes: A=65, B=66, ...)
        byte[] byteArray = {65, 66, 67, 68, 69};
        String fromBytes = new String(byteArray);

        // 5. Creating an empty String
        String empty = "";

        System.out.println("String Literal       : " + literal);
        System.out.println("Using new String()   : " + usingNew);
        System.out.println("From char array      : " + fromChars);
        System.out.println("From byte array      : " + fromBytes);
        System.out.println("Empty String         : \"" + empty + "\" (length: " + empty.length() + ")");

        // String Constant Pool note:
        // Reusing the same literal points to the exact same object in the pool.
        String s1 = "CoreJava";
        String s2 = "CoreJava";
        String s3 = new String("CoreJava");
        String s4 = new String("CoreJava");

        System.out.println("\nString Pool Check:");
        System.out.println("s1 == s2 (literals)           : " + (s1 == s2));
        System.out.println("s1 == s3 (literal vs new)     : " + (s1 == s3));
        System.out.println("s3 == s4 (two new objects)    : " + (s3 == s4));
        // intern() returns the canonical reference from the String Constant Pool
        System.out.println("s1 == s3.intern() (after intern): " + (s1 == s3.intern()));
    }
}
