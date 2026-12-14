
package edu.haramaya.cosc3053.day18;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Custom Exception
class LibraryException extends RuntimeException {
    public LibraryException(String message) {
        super(message);
    }
}

// Book class: encapsulation
class Book {
    private final String id;
    private final String title;
    private final String author;
    private boolean borrowed;

    private Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    // Factory method
    public static Book create(String id, String title, String author) {
        return new Book(id, title, author);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    void borrow() {
        if (borrowed) {
            throw new LibraryException("Book is already borrowed!");
        }
        borrowed = true;
    }

    void returnBook() {
        if (!borrowed) {
            throw new LibraryException("Book is not borrowed!");
        }
        borrowed = false;
    }
}

// Library class: in-memory repository
class Library {

    private final Map<String, Book> books = new LinkedHashMap<>();

    // Book registration
    public void registerBook(String id, String title, String author) {

        if (books.containsKey(id)) {
            throw new LibraryException("Book ID already exists!");
        }

        Book book = Book.create(id, title, author);
        books.put(id, book);
    }

    // Stream API search
    public List<Book> searchByTitle(String keyword) {

        return books.values().stream()
                .filter(book -> book.getTitle()
                        .toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

    // Borrow operation
    public void borrowBook(String id) {

        Book book = books.get(id);

        if (book == null) {
            throw new LibraryException("Book not found!");
        }

        book.borrow();
    }

    // Return operation
    public void returnBook(String id) {

        Book book = books.get(id);

        if (book == null) {
            throw new LibraryException("Book not found!");
        }

        book.returnBook();
    }

    public int getBookCount() {
        return books.size();
    }
}

// Main application
public class LibrarySystem {

    public static void main(String[] args) {

        System.out.println(
                "=== MILESTONE 1 CAPSTONE: LIBRARY MANAGEMENT SYSTEM ==="
        );

        Library library = new Library();

        // 1. Register books
        library.registerBook("B001", "Java Programming", "James Gosling");
        library.registerBook("B002", "Database Systems", "Elmasri");
        library.registerBook("B003", "Data Structures", "Mark Allen");

        System.out.println("1. Book Registration \u2705");

        // 2. Search using Stream API
        List<Book> results = library.searchByTitle("Java");

        if (results.isEmpty()) {
            throw new LibraryException("Search test failed!");
        }

        System.out.println("2. Stream API Search \u2705");

        // 3. Borrow and return
        library.borrowBook("B001");

        if (!library.searchByTitle("Java").get(0).isBorrowed()) {
            throw new LibraryException("Borrow test failed!");
        }

        library.returnBook("B001");

        if (library.searchByTitle("Java").get(0).isBorrowed()) {
            throw new LibraryException("Return test failed!");
        }

        System.out.println("3. Borrow / Return Invariants \u2705");
    }
}

