package model;

import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int    id;
    private String title;
    private String author;
    private String publisher;
    private int    year;
    private int    pages;
    private double price;

    public Book() {
        this.id        = 0;
        this.title     = "";
        this.author    = "";
        this.publisher = "";
        this.year      = 0;
        this.pages     = 0;
        this.price     = 0.0;
    }

    public Book(int id, String title, String author,
                String publisher, int year, int pages, double price) {
        this.id        = id;
        this.title     = title;
        this.author    = author;
        this.publisher = publisher;
        this.year      = year;
        this.pages     = pages;
        this.price     = price;
    }

    public int    getId()                         { return id; }
    public void   setId(int id)                   { this.id = id; }

    public String getTitle()                      { return title; }
    public void   setTitle(String title)          { this.title = title; }

    public String getAuthor()                     { return author; }
    public void   setAuthor(String author)        { this.author = author; }

    public String getPublisher()                  { return publisher; }
    public void   setPublisher(String publisher)  { this.publisher = publisher; }

    public int    getYear()                       { return year; }
    public void   setYear(int year)               { this.year = year; }

    public int    getPages()                      { return pages; }
    public void   setPages(int pages)             { this.pages = pages; }

    public double getPrice()                      { return price; }
    public void   setPrice(double price)          { this.price = price; }

    public String toCsvLine() {
        return id + ";" + title + ";" + author + ";" +
                publisher + ";" + year + ";" + pages + ";" + price;
    }

    public static Book fromCsvLine(String line) {
        String[] p = line.split(";", -1);
        if (p.length != 7) throw new IllegalArgumentException("Invalid line format: " + line);
        return new Book(
                Integer.parseInt(p[0].trim()),
                p[1].trim(),
                p[2].trim(),
                p[3].trim(),
                Integer.parseInt(p[4].trim()),
                Integer.parseInt(p[5].trim()),
                Double.parseDouble(p[6].trim())
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Book{id=%-3d | title=%-35s | author=%-25s | publisher=%-15s | year=%d | pages=%4d | price=%.2f}",
                id, title, author, publisher, year, pages, price
        );
    }
}