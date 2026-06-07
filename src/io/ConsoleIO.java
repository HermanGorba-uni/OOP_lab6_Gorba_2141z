package io;

import model.Book;
import model.Library;

import java.util.Scanner;

public class ConsoleIO {

    private final Scanner scanner;

    public ConsoleIO(Scanner scanner) {
        this.scanner = scanner;
    }

    // Output helpers

    public void printSeparator() {
        System.out.println("=".repeat(110));
    }

    public void printHeader(String title) {
        printSeparator();
        System.out.println("  " + title);
        printSeparator();
    }

    public void printBook(Book book) {
        System.out.println("  " + book);
    }

    public void printBooks(Book[] books, String emptyMessage) {
        if (books == null || books.length == 0) {
            System.out.println("  [" + emptyMessage + "]");
        } else {
            for (Book b : books) printBook(b);
        }
    }

    public void printAuthors(String[] authors, String emptyMessage) {
        if (authors == null || authors.length == 0) {
            System.out.println("  [" + emptyMessage + "]");
        } else {
            for (int i = 0; i < authors.length; i++) {
                System.out.printf("  %2d. %s%n", i + 1, authors[i]);
            }
        }
    }

    public void printAllBooks(Library library) {
        printHeader("BOOK CATALOG  (total: " + library.getCount() + " / " + Library.MAX_SIZE + ")");
        printBooks(library.toArray(), "The library is empty");
        System.out.println();
    }

    public void printMessage(String msg) {
        System.out.println("  >> " + msg);
    }

    public void printError(String msg) {
        System.out.println("  [!] ERROR: " + msg);
    }

    // Input helpers

    public String readLine(String prompt) {
        System.out.print("  " + prompt + ": ");
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print("  " + prompt + ": ");
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                printError("Please enter an integer number.");
            }
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print("  " + prompt + ": ");
                double value = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                return value;
            } catch (NumberFormatException e) {
                printError("Please enter a valid number (e.g., 125.50).");
            }
        }
    }

    // Book input wizard

    public Book readBook(Library library) {
        System.out.println();
        printSeparator();
        System.out.println("  Entering a New Book");
        printSeparator();

        int id; // maybe I should have made this auto-incrementing, but let's allow user to choose it for now
        while (true) {
            id = readInt("Book ID");
            if (library.findById(id) != null) {
                printError("A book with id=" + id + " already exists. Please enter a different ID.");
            } else {
                break;
            }
        }

        String title     = readLine("Title");
        String author    = readLine("Author");
        String publisher = readLine("Publisher");
        int    year      = readInt("Year of publication");
        int    pages     = readInt("Number of pages");
        double price     = readDouble("Price");

        return new Book(id, title, author, publisher, year, pages, price);
    }

    // Menu

    public void printMenu() {
        System.out.println();
        printSeparator();
        System.out.println("  MAIN MENU");
        printSeparator();
        System.out.println("  --- View ---");
        System.out.println("  1. Display entire catalog");
        System.out.println("  --- Edit ---");
        System.out.println("  2. Add a book");
        System.out.println("  3. Delete a book by ID");
        System.out.println("  --- Search / Filtering ---");
        System.out.println("  4. Books by a specific author (sorted by year ascending)");
        System.out.println("  5. Books by a specific publisher");
        System.out.println("  6. Books published after a specific year");
        System.out.println("  7. List of all authors in alphabetical order");
        System.out.println("  --- File Operations ---");
        System.out.println("  8. Save to text file");
        System.out.println("  9. Load from text file");
        System.out.println(" 10. Save to binary file");
        System.out.println(" 11. Load from binary file");
        System.out.println("  --- ---");
        System.out.println("  0. Exit");
        printSeparator();
        System.out.print("  Your choice: ");
    }

    public int readMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}