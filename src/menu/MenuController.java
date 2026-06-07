package menu;

import io.ConsoleIO;
import io.FileIO;
import logic.BusinessLogic;
import model.Book;
import model.Library;

public class MenuController {

    private static final String TEXT_FILE   = "library.csv";
    private static final String BINARY_FILE = "library.bin";

    private final Library   library;
    private final ConsoleIO console;
    private final FileIO    fileIO;

    public MenuController(Library library, ConsoleIO console, FileIO fileIO) {
        this.library = library;
        this.console = console;
        this.fileIO  = fileIO;
    }

    // Main loop
    public void run() {
        boolean running = true;
        while (running) {
            console.printMenu();
            int choice = console.readMenuChoice();
            System.out.println();

            switch (choice) {
                case 1  -> handleShowAll();
                case 2  -> handleAddBook();
                case 3  -> handleRemoveBook();
                case 4  -> handleFindByAuthor();
                case 5  -> handleFindByPublisher();
                case 6  -> handleFindAfterYear();
                case 7  -> handleShowAuthors();
                case 8  -> handleSaveText();
                case 9  -> handleLoadText();
                case 10 -> handleSaveBinary();
                case 11 -> handleLoadBinary();
                case 0  -> running = false;
                default -> console.printError("Invalid choice. Please try again.");
            }
        }
        console.printMessage("Goodbye!");
    }

    // Handlers

    private void handleShowAll() {
        console.printAllBooks(library);
    }

    private void handleAddBook() {
        if (library.isFull()) {
            console.printError("The library is full (max " + Library.MAX_SIZE + " books).");
            return;
        }
        Book book = console.readBook(library);
        library.add(book);
        console.printMessage("Book successfully added: " + book.getTitle());
    }

    private void handleRemoveBook() {
        if (library.isEmpty()) {
            console.printMessage("The library is empty - nothing to delete.");
            return;
        }
        int id = console.readInt("Enter book ID to delete");
        boolean removed = library.removeById(id);
        if (removed) {
            console.printMessage("Book with id=" + id + " successfully deleted.");
        } else {
            console.printError("Book with id=" + id + " not found.");
        }
    }

    private void handleFindByAuthor() {
        String author = console.readLine("Enter author's name");
        Book[] result = BusinessLogic.findByAuthorSortedByYear(library, author);
        console.printHeader("a) Books by author \"" + author + "\" (sorted by year ascending)");
        console.printBooks(result, "No books found by this author");
        System.out.println();
    }

    private void handleFindByPublisher() {
        String publisher = console.readLine("Enter publisher's name");
        Book[] result = BusinessLogic.findByPublisher(library, publisher);
        console.printHeader("b) Books published by \"" + publisher + "\"");
        console.printBooks(result, "No books found by this publisher");
        System.out.println();
    }

    private void handleFindAfterYear() {
        int year = console.readInt("Enter year (searching for books published AFTER this year)");
        Book[] result = BusinessLogic.findAfterYear(library, year);
        console.printHeader("c) Books published after " + year);
        console.printBooks(result, "No such books found");
        System.out.println();
    }

    private void handleShowAuthors() {
        String[] authors = BusinessLogic.getAuthorsAlphabetically(library);
        console.printHeader("d) List of authors (alphabetical order)");
        console.printAuthors(authors, "No authors found (the library is empty)");
        System.out.println();
    }

    private void handleSaveText() {
        String error = fileIO.saveToTextFile(library, TEXT_FILE);
        if (error == null) {
            console.printMessage("Successfully saved to text file: " + TEXT_FILE
                    + "  (" + library.getCount() + " records)");
        } else {
            console.printError(error);
        }
    }

    private void handleLoadText() {
        String error = fileIO.loadFromTextFile(library, TEXT_FILE);
        if (error == null) {
            console.printMessage("Successfully loaded from text file: " + TEXT_FILE
                    + "  (" + library.getCount() + " records)");
        } else {
            console.printError(error);
        }
    }

    private void handleSaveBinary() {
        String error = fileIO.saveToBinaryFile(library, BINARY_FILE);
        if (error == null) {
            console.printMessage("Successfully saved to binary file: " + BINARY_FILE
                    + "  (" + library.getCount() + " records)");
        } else {
            console.printError(error);
        }
    }

    private void handleLoadBinary() {
        String error = fileIO.loadFromBinaryFile(library, BINARY_FILE);
        if (error == null) {
            console.printMessage("Successfully loaded from binary file: " + BINARY_FILE
                    + "  (" + library.getCount() + " records)");
        } else {
            console.printError(error);
        }
    }
}