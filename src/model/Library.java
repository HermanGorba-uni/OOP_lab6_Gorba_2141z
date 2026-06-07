package model;

public class Library {

    public static final int MAX_SIZE = 100;

    private Book[] books;
    private int    count;

    public Library() {
        this.books = new Book[MAX_SIZE];
        this.count = 0;
    }


    public int getCount() { return count; }

    public Book[] getBooks() { return books; }

    public Book[] toArray() {
        Book[] result = new Book[count];
        System.arraycopy(books, 0, result, 0, count);
        return result;
    }

    public boolean add(Book book) {
        if (count >= MAX_SIZE) return false;
        books[count++] = book;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                System.arraycopy(books, i + 1, books, i, count - i - 1);
                books[--count] = null;
                return true;
            }
        }
        return false;
    }

    public Book findById(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) return books[i];
        }
        return null;
    }

    public void setAll(Book[] newBooks, int newCount) {
        this.books = new Book[MAX_SIZE];
        this.count = Math.min(newCount, MAX_SIZE);
        System.arraycopy(newBooks, 0, this.books, 0, this.count);
    }

    public boolean isEmpty() { return count == 0; }

    public boolean isFull()  { return count >= MAX_SIZE; }
}
