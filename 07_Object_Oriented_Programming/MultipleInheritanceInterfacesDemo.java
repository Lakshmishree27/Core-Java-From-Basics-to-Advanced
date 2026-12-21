/*
 * Topic         : Object-Oriented Programming
 * Program       : MultipleInheritanceInterfacesDemo.java
 * Objective     : Demonstrate achieving multiple inheritance of type in Java by
 *                 implementing multiple interfaces in a single class.
 * Compile       : javac MultipleInheritanceInterfacesDemo.java
 * Run           : java MultipleInheritanceInterfacesDemo
 * Sample Output :
 * Printing document: Report.pdf
 * Scanning document: Report.pdf
 * Faxing document: Report.pdf
 */

// Java classes cannot extend multiple classes, but CAN implement multiple interfaces
interface MultiPrintable {
    void print(String document);
}

interface MultiScannable {
    void scan(String document);
}

interface MultiFaxable {
    void fax(String document);
}

class MultiAllInOnePrinter implements MultiPrintable, MultiScannable, MultiFaxable {
    @Override
    public void print(String document) {
        System.out.println("Printing document: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("Scanning document: " + document);
    }

    @Override
    public void fax(String document) {
        System.out.println("Faxing document: " + document);
    }
}

public class MultipleInheritanceInterfacesDemo {
    public static void main(String[] args) {
        MultiAllInOnePrinter machine = new MultiAllInOnePrinter();
        String file = "Report.pdf";

        machine.print(file);
        machine.scan(file);
        machine.fax(file);
    }
}
