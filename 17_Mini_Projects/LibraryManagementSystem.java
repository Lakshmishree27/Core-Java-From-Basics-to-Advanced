/*
 * Topic      : Mini Projects
 * Program    : LibraryManagementSystem.java
 * Objective  : Build a menu-driven console library app supporting adding books, viewing
 *              books, issuing a book, returning a book, and searching by title.
 * Compile    : javac LibraryManagementSystem.java
 * Run        : java LibraryManagementSystem
 * Sample Input:
 * 1
 * 201
 * Clean Code
 * Robert Martin
 * 2
 * 3
 * 201
 * 5
 * Clean
 * 4
 * 201
 * 6
 * Sample Output:
 * === Library Management System ===
 *
 * --- Menu ---
 * 1. Add Book
 * 2. View All Books
 * 3. Issue Book
 * 4. Return Book
 * 5. Search Book by Title
 * 6. Exit
 * Enter choice: 1
 * Enter Book ID: 201
 * Enter Title: Clean Code
 * Enter Author: Robert Martin
 * Book added successfully!
 *
 * ...
 * Enter choice: 2
 * ID    Title                Author             Status
 * --------------------------------------------------------
 * 201   Clean Code           Robert Martin      Available
 *
 * ...
 * Enter choice: 3
 * Enter Book ID to issue: 201
 * Book 'Clean Code' issued successfully!
 *
 * ...
 * Enter choice: 5
 * Enter title keyword: Clean
 * Matching Books:
 *   ID: 201 | Title: Clean Code | Author: Robert Martin | Status: Issued
 *
 * ...
 * Enter choice: 4
 * Enter Book ID to return: 201
 * Book 'Clean Code' returned successfully!
 *
 * ...
 * Enter choice: 6
 * Exiting Library Management System. Goodbye!
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Unique helper model class for LibraryManagementSystem
class LmsBook {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;

    public LmsBook(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public String getStatus() {
        return issued ? "Issued" : "Available";
    }
}

public class LibraryManagementSystem {
    private static final Map<Integer, LmsBook> books = new HashMap<Integer, LmsBook>();

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private static String readNonEmpty(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static void addBook(Scanner scanner) {
        int id = readInt(scanner, "Enter Book ID: ");
        if (books.containsKey(id)) {
            System.out.println("A book with ID " + id + " already exists.");
            return;
        }
        String title = readNonEmpty(scanner, "Enter Title: ");
        String author = readNonEmpty(scanner, "Enter Author: ");
        books.put(id, new LmsBook(id, title, author));
        System.out.println("Book added successfully!");
    }

    private static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("Library catalog is empty.");
            return;
        }
        System.out.printf("%-5s %-20s %-18s %s%n", "ID", "Title", "Author", "Status");
        System.out.println("--------------------------------------------------------");
        for (LmsBook book : books.values()) {
            System.out.printf("%-5d %-20s %-18s %s%n",
                book.getId(), book.getTitle(), book.getAuthor(), book.getStatus());
        }
    }

    private static void issueBook(Scanner scanner) {
        int id = readInt(scanner, "Enter Book ID to issue: ");
        LmsBook book = books.get(id);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book '" + book.getTitle() + "' is already issued.");
            return;
        }
        book.setIssued(true);
        System.out.println("Book '" + book.getTitle() + "' issued successfully!");
    }

    private static void returnBook(Scanner scanner) {
        int id = readInt(scanner, "Enter Book ID to return: ");
        LmsBook book = books.get(id);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isIssued()) {
            System.out.println("Book '" + book.getTitle() + "' is already in the library.");
            return;
        }
        book.setIssued(false);
        System.out.println("Book '" + book.getTitle() + "' returned successfully!");
    }

    private static void searchByTitle(Scanner scanner) {
        String keyword = readNonEmpty(scanner, "Enter title keyword: ").toLowerCase();
        boolean found = false;
        for (LmsBook book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword)) {
                if (!found) {
                    System.out.println("Matching Books:");
                    found = true;
                }
                System.out.println("  ID: " + book.getId()
                    + " | Title: " + book.getTitle()
                    + " | Author: " + book.getAuthor()
                    + " | Status: " + book.getStatus());
            }
        }
        if (!found) {
            System.out.println("No books matched '" + keyword + "'.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Library Management System ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book by Title");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    addBook(scanner);
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    issueBook(scanner);
                    break;
                case 4:
                    returnBook(scanner);
                    break;
                case 5:
                    searchByTitle(scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
