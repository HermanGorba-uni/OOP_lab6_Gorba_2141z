package logic;

import model.Book;
import model.Library;

import java.util.Arrays;
import java.util.Comparator;

public class BusinessLogic {

    // a) Books by author, sorted by year ASC
    public static Book[] findByAuthorSortedByYear(Library library, String author) {
        Book[] all = library.toArray();
        int matchCount = 0;

        for (Book b : all) {
            if (b.getAuthor().equalsIgnoreCase(author)) matchCount++;
        }

        Book[] result = new Book[matchCount];
        int idx = 0;
        for (Book b : all) {
            if (b.getAuthor().equalsIgnoreCase(author)) result[idx++] = b;
        }

        Arrays.sort(result, Comparator.comparingInt(Book::getYear));
        return result;
    }

    // b) Books by publisher
    public static Book[] findByPublisher(Library library, String publisher) {
        Book[] all = library.toArray();
        int matchCount = 0;

        for (Book b : all) {
            if (b.getPublisher().equalsIgnoreCase(publisher)) matchCount++;
        }

        Book[] result = new Book[matchCount];
        int idx = 0;
        for (Book b : all) {
            if (b.getPublisher().equalsIgnoreCase(publisher)) result[idx++] = b;
        }
        return result;
    }

    // c) Books published after a given year
    public static Book[] findAfterYear(Library library, int fromYear) {
        Book[] all = library.toArray();
        int matchCount = 0;

        for (Book b : all) {
            if (b.getYear() > fromYear) matchCount++;
        }

        Book[] result = new Book[matchCount];
        int idx = 0;
        for (Book b : all) {
            if (b.getYear() > fromYear) result[idx++] = b;
        }
        return result;
    }

    // d) Unique authors in alphabetical order
    public static String[] getAuthorsAlphabetically(Library library) {
        Book[] all = library.toArray();
        // Collect unique
        String[] temp = new String[all.length];
        int unique = 0;
        for (Book b : all) {
            String author = b.getAuthor();
            boolean found = false;
            for (int i = 0; i < unique; i++) {
                if (temp[i].equalsIgnoreCase(author)) { found = true; break; }
            }
            if (!found) temp[unique++] = author;
        }
        String[] result = new String[unique];
        System.arraycopy(temp, 0, result, 0, unique);
        Arrays.sort(result, String.CASE_INSENSITIVE_ORDER);
        return result;
    }
}
