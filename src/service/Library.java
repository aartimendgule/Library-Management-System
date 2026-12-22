package service;

import java.util.ArrayList;
import java.util.Iterator;
import model.Book;

public class Library {

    // Stores all books in the library
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // 1. Add a new book
    public void addBook(Book book) {

        if (book == null) {
            System.out.println("Invalid book details!");
            return;
        }

        // Check for duplicate book ID
        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // 2. View all books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("\n========== ALL BOOKS ==========");

        for (Book book : books) {
            book.displayBook();
        }

        System.out.println("Total Books: " + books.size());
    }

    // 3. Search book by ID
    public void searchBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {
                System.out.println("\nBook Found!");
                book.displayBook();
                return;
            }
        }

        System.out.println("Book not found with ID: " + id);
    }

    // 3. Search book by title
    public void searchBook(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                System.out.println("\nBook Found!");
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found with title: " + title);
        }
    }

    // 4. Issue a book
    public void issueBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {

                if (book.isAvailable()) {

                    book.setAvailable(false);

                    System.out.println(
                        "Book issued successfully!"
                    );

                } else {

                    System.out.println(
                        "Sorry! This book is already issued."
                    );
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // 5. Return a book
    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {

                if (!book.isAvailable()) {

                    book.setAvailable(true);

                    System.out.println(
                        "Book returned successfully!"
                    );

                } else {

                    System.out.println(
                        "This book is already available."
                    );
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // 6. Remove a book
    public void removeBook(int id) {

        Iterator<Book> iterator = books.iterator();

        while (iterator.hasNext()) {

            Book book = iterator.next();

            if (book.getBookId() == id) {

                if (!book.isAvailable()) {

                    System.out.println(
                        "Cannot remove an issued book!"
                    );

                    return;
                }

                iterator.remove();

                System.out.println(
                    "Book removed successfully!"
                );

                return;
            }
        }

        System.out.println("Book not found!");
    }
}
