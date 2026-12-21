/*
 * Topic         : Strings
 * Program       : StringComparisonDemo.java
 * Objective     : Compare ==, equals(), equalsIgnoreCase(), and compareTo() in Java.
 * Compile       : javac StringComparisonDemo.java
 * Run           : java StringComparisonDemo
 * Sample Output :
 * Reference comparison (==):
 * s1 == s2 : true
 * s1 == s3 : false
 *
 * Content comparison (equals / equalsIgnoreCase):
 * s1.equals(s2)           : true
 * s1.equals(s3)           : true
 * s1.equals(s4)           : false
 * s1.equalsIgnoreCase(s4) : true
 *
 * Lexicographical comparison (compareTo):
 * "Apple".compareTo("Apple")  : 0
 * "Apple".compareTo("Banana") : -1
 * "Banana".compareTo("Apple") : 1
 * "Java".compareToIgnoreCase("java") : 0
 */

public class StringComparisonDemo {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";             // Same literal from String Constant Pool
        String s3 = new String("Java"); // Separate object on Heap
        String s4 = "java";             // Different case

        // '==' compares memory references (whether both point to the same object)
        System.out.println("Reference comparison (==):");
        System.out.println("s1 == s2 : " + (s1 == s2));
        System.out.println("s1 == s3 : " + (s1 == s3));

        // equals() compares character-by-character content (case-sensitive)
        System.out.println("\nContent comparison (equals / equalsIgnoreCase):");
        System.out.println("s1.equals(s2)           : " + s1.equals(s2));
        System.out.println("s1.equals(s3)           : " + s1.equals(s3));
        System.out.println("s1.equals(s4)           : " + s1.equals(s4));
        // equalsIgnoreCase() ignores letter case
        System.out.println("s1.equalsIgnoreCase(s4) : " + s1.equalsIgnoreCase(s4));

        // compareTo() returns 0 if equal, < 0 if smaller, > 0 if larger (Unicode order)
        String a = "Apple";
        String b = "Banana";
        System.out.println("\nLexicographical comparison (compareTo):");
        System.out.println("\"Apple\".compareTo(\"Apple\")  : " + a.compareTo("Apple"));
        System.out.println("\"Apple\".compareTo(\"Banana\") : " + a.compareTo(b));
        System.out.println("\"Banana\".compareTo(\"Apple\") : " + b.compareTo(a));
        System.out.println("\"Java\".compareToIgnoreCase(\"java\") : " + s1.compareToIgnoreCase(s4));
    }
}
