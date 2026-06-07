package main;

import io.ConsoleIO;
import io.FileIO;
import menu.MenuController;
import model.Book;
import model.Library;

import java.util.Scanner;

public class Main {

    // Seed data (same as Lab 2)
    public static void seedLibrary(Library library) {
        Book[] books = {
            new Book(1,  "Кобзар",                           "Тарас Шевченко",        "Publisher123", 1840, 312,  1500.00),
            new Book(2,  "Лісова пісня",                     "Леся 3Українка",         "Publisher345", 1911, 128,   400.00),
            new Book(3,  "Тіні забутих предків",             "Михайло Коцюбинський",  "Publisher123", 1911,  96,   400.00),
            new Book(4,  "Захар Беркут",                     "Іван Франко",           "Publisher345", 1883, 160,   350.00),
            new Book(5,  "Чорна рада",                       "Пантелеймон Куліш",     "Publisher324", 1857, 288,   400.00),
            new Book(6,  "Мартин Боруля",                    "Іван Карпенко-Карий",   "Publisher231", 1891, 144,   395.00),
            new Book(7,  "Хіба ревуть воли, як ясла повні?", "Панас Мирний",          "Publisher132", 1880, 448,   290.00),
            new Book(8,  "Інститутка",                       "Марко Вовчок",          "Publisher231", 1860,  80,   290.00),
            new Book(9,  "Камінний хрест",                   "Василь Стефаник",       "Publisher321", 1900, 112,   300.00),
            new Book(10, "Intermezzo",                       "Михайло Коцюбинський",  "Publisher432", 1908,  64,   385.00),
            new Book(11, "Місто",                            "Валер'ян Підмогильний", "Publisher123", 1928, 320,   310.00),
            new Book(12, "Тигролови",                        "Іван Багряний",         "Publisher432", 1944, 352,   430.00)
        };
        for (Book b : books) library.add(b);
    }

    public static void main(String[] args) {

        Library library = new Library();
        seedLibrary(library); // pre-load demo data

        Scanner scanner = new Scanner(System.in, "UTF-8");
        ConsoleIO console = new ConsoleIO(scanner);
        FileIO fileIO  = new FileIO();

        MenuController controller = new MenuController(library, console, fileIO);

        System.out.println("  Welcome to the Library Management System!");
        System.out.println("  Initial data loaded (" + library.getCount() + " books).");

        controller.run();

        scanner.close();
    }
}
