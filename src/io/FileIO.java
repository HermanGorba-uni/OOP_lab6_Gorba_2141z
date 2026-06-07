package io;

import model.Book;
import model.Library;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileIO {

    // Text file

    public String saveToTextFile(Library library, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {

            bw.write("# Books library - CSV format");
            bw.newLine();
            bw.write("# id;title;author;publisher;year;pages;price");
            bw.newLine();

            Book[] books = library.toArray();
            for (Book b : books) {
                bw.write(b.toCsvLine());
                bw.newLine();
            }
            return null; // success

        } catch (FileNotFoundException e) {
            return "File not found or no write permissions: " + filePath;
        } catch (IOException e) {
            return "Error writing to file: " + e.getMessage();
        }
    }

    public String loadFromTextFile(Library library, String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return "File does not exist: " + filePath;
        }

        Library temp = new Library();
        int lineNumber = 0;

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue; // skip comments

                try {
                    Book book = Book.fromCsvLine(line);
                    if (!temp.add(book)) {
                        return "Maximum number of books exceeded (" + Library.MAX_SIZE + ")";
                    }
                } catch (IllegalArgumentException e) {
                    return "Parsing error at line " + lineNumber + ": " + e.getMessage();
                }
            }

            // commit only after full successful read
            library.setAll(temp.getBooks(), temp.getCount());
            return null; // success

        } catch (FileNotFoundException e) {
            return "File not found: " + filePath;
        } catch (IOException e) {
            return "Error reading file: " + e.getMessage();
        }
    }

    // Binary file

    public String saveToBinaryFile(Library library, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(filePath)))) {

            Book[] books = library.toArray();
            oos.writeInt(books.length);
            for (Book b : books) {
                oos.writeObject(b);
            }
            return null; // success

        } catch (FileNotFoundException e) {
            return "Could not create file: " + filePath;
        } catch (IOException e) {
            return "Binary write error: " + e.getMessage();
        }
    }

    public String loadFromBinaryFile(Library library, String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return "File does not exist: " + filePath;
        }

        Library temp = new Library();

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {

            int count = ois.readInt();
            for (int i = 0; i < count; i++) {
                Object obj = ois.readObject();
                if (!(obj instanceof model.Book)) {
                    return "The file contains an object of an invalid type.";
                }
                Book book = (Book) obj;
                if (!temp.add(book)) {
                    return "Maximum number of books exceeded (" + Library.MAX_SIZE + ")";
                }
            }

            // commit only after full successful read
            library.setAll(temp.getBooks(), temp.getCount());
            return null; // success

        } catch (FileNotFoundException e) {
            return "File not found: " + filePath;
        } catch (ClassNotFoundException e) {
            return "Unknown class in the binary file (the file might be outdated).";
        } catch (InvalidClassException e) {
            return "Incompatible version of the Book class in the file: " + e.getMessage();
        } catch (StreamCorruptedException e) {
            return "The file is corrupted or has an invalid format.";
        } catch (IOException e) {
            return "Binary read error: " + e.getMessage();
        }
    }
}