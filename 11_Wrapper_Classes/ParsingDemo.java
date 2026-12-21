/*
 * Topic       : Wrapper Classes
 * Program     : Parsing Strings to Primitives
 * Objective   : Demonstrate converting String values into primitives and wrapper
 *               objects using parseXxx(), valueOf(), and toString(), plus handling
 *               invalid numeric input with NumberFormatException.
 *
 * Compile     : javac ParsingDemo.java
 * Run         : java ParsingDemo
 *
 * Sample Output:
 * Parsed int        : 125 (125 + 25 = 150)
 * Parsed double     : 45.67
 * Parsed long       : 9876543210
 * Parsed boolean    : true
 * Integer.valueOf() : 500
 * Number to String  : "2026" (length = 4)
 * Invalid input 'abc' triggered NumberFormatException: For input string: "abc"
 */

public class ParsingDemo {
    public static void main(String[] args) {
        // 1. Parsing Strings to primitive values using parseXxx()
        int intValue = Integer.parseInt("125");
        double doubleValue = Double.parseDouble("45.67");
        long longValue = Long.parseLong("9876543210");
        boolean booleanValue = Boolean.parseBoolean("true");

        System.out.println("Parsed int        : " + intValue + " (" + intValue + " + 25 = " + (intValue + 25) + ")");
        System.out.println("Parsed double     : " + doubleValue);
        System.out.println("Parsed long       : " + longValue);
        System.out.println("Parsed boolean    : " + booleanValue);

        // 2. Converting String to wrapper object using valueOf()
        Integer wrappedInt = Integer.valueOf("500");
        System.out.println("Integer.valueOf() : " + wrappedInt);

        // 3. Converting primitive/wrapper back to String using toString()
        String yearText = Integer.toString(2026);
        System.out.println("Number to String  : \"" + yearText + "\" (length = " + yearText.length() + ")");

        // 4. Handling invalid numeric format safely
        String badInput = "abc";
        try {
            int parsed = Integer.parseInt(badInput);
            System.out.println("Parsed bad input: " + parsed);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input '" + badInput + "' triggered NumberFormatException: " + e.getMessage());
        }
    }
}
