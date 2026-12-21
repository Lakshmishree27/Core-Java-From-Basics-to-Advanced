/*
 * Topic         : Strings
 * Program       : StringConcatenationDemo.java
 * Objective     : Demonstrate concatenating Strings using +, concat(), and String.join().
 * Compile       : javac StringConcatenationDemo.java
 * Run           : java StringConcatenationDemo
 * Sample Output :
 * Using + operator : Hello World
 * + with numbers   : Score: 1020
 * + with grouping  : Score: 30
 * Number first +   : 30 Score
 * Using concat()   : Hello World
 * Using String.join (words) : Java - Python - C++
 * Using String.join (array) : Red, Green, Blue
 */

public class StringConcatenationDemo {
    public static void main(String[] args) {
        String first = "Hello";
        String second = "World";

        // 1. Using the '+' operator
        String combinedPlus = first + " " + second;
        System.out.println("Using + operator : " + combinedPlus);

        // Watch out for left-to-right evaluation when mixing Strings and numbers
        System.out.println("+ with numbers   : " + "Score: " + 10 + 20);
        System.out.println("+ with grouping  : " + "Score: " + (10 + 20));
        System.out.println("Number first +   : " + (10 + 20 + " Score"));

        // 2. Using concat() method (only accepts String; throws NullPointerException on null)
        String combinedConcat = first.concat(" ").concat(second);
        System.out.println("Using concat()   : " + combinedConcat);

        // 3. Using String.join(delimiter, elements...) - introduced in Java 8
        String languages = String.join(" - ", "Java", "Python", "C++");
        System.out.println("Using String.join (words) : " + languages);

        String[] colors = {"Red", "Green", "Blue"};
        String colorList = String.join(", ", colors);
        System.out.println("Using String.join (array) : " + colorList);
    }
}
