/*
 * Topic         : Strings
 * Program       : StringMethodsDemo.java
 * Objective     : Demonstrate commonly used built-in String methods in Java.
 * Compile       : javac StringMethodsDemo.java
 * Run           : java StringMethodsDemo
 * Sample Output :
 * Original      : '  Hello, Java Programming!  '
 * length()      : 28
 * trim()        : 'Hello, Java Programming!'
 * charAt(0)     : H
 * substring(7,11): Java
 * toUpperCase() : HELLO, JAVA PROGRAMMING!
 * toLowerCase() : hello, java programming!
 * replace()     : Hello, Core Java Programming!
 * contains("Java")    : true
 * startsWith("Hello") : true
 * endsWith("!")       : true
 * indexOf("Java")     : 7
 * isEmpty() on ""     : true
 * isEmpty() on trimmed: false
 * split(" ") words:
 * - Hello,
 * - Java
 * - Programming!
 */

public class StringMethodsDemo {
    public static void main(String[] args) {
        String raw = "  Hello, Java Programming!  ";
        System.out.println("Original      : '" + raw + "'");

        // length() returns total characters including spaces
        System.out.println("length()      : " + raw.length());

        // trim() removes leading and trailing spaces
        String trimmed = raw.trim();
        System.out.println("trim()        : '" + trimmed + "'");

        // charAt(index) returns the character at the given 0-based index
        System.out.println("charAt(0)     : " + trimmed.charAt(0));

        // substring(start, end) extracts characters from start up to end - 1
        System.out.println("substring(7,11): " + trimmed.substring(7, 11));

        // Case conversion methods (Strings are immutable; new Strings are returned)
        System.out.println("toUpperCase() : " + trimmed.toUpperCase());
        System.out.println("toLowerCase() : " + trimmed.toLowerCase());

        // replace(old, new) replaces all matching substrings
        System.out.println("replace()     : " + trimmed.replace("Java", "Core Java"));

        // Inspection methods
        System.out.println("contains(\"Java\")    : " + trimmed.contains("Java"));
        System.out.println("startsWith(\"Hello\") : " + trimmed.startsWith("Hello"));
        System.out.println("endsWith(\"!\")       : " + trimmed.endsWith("!"));
        System.out.println("indexOf(\"Java\")     : " + trimmed.indexOf("Java"));

        // isEmpty() returns true only when length is 0
        String empty = "";
        System.out.println("isEmpty() on \"\"     : " + empty.isEmpty());
        System.out.println("isEmpty() on trimmed: " + trimmed.isEmpty());

        // split(delimiter) breaks a String into a String array
        String[] words = trimmed.split(" ");
        System.out.println("split(\" \") words:");
        for (String word : words) {
            System.out.println("- " + word);
        }
    }
}
