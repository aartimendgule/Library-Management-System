
package model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean available;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setter
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display book details
    public void displayBook() {
        System.out.println("--------------------------------");
        System.out.println("Book ID    : " + bookId);
        System.out.println("Book Title : " + title);
        System.out.println("Author     : " + author);
        System.out.println("Status     : " +
                (available ? "Available" : "Issued"));
        System.out.println("--------------------------------");
    }
}
