
package app;

import java.util.Scanner;
import model.Book;
import service.Library;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("======================================");
        System.out.println("Welcome to Library Management System!");

        int choice;

        do {
            displayMenu();

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    removeBook();
                    break;

                case 7:
                    System.out.println("\nThank you for using");
                    System.out.println("Library Management System!");
                    System.out.println("Application closed successfully.");
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please select 1 to 7."
                    );
            }

        } while (choice != 7);

        sc.close();
    }

    // Display main menu
    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Remove Book");
        System.out.println("7. Exit");
        System.out.println("================================");
    }

    // Read valid integer input
    private static int readInteger(String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a number."
                );
            }
        }
    }

    // 1. Add book
    private static void addBook() {

        System.out.println("\n----- ADD NEW BOOK -----");

        int id = readInteger("Enter Book ID: ");

        if (id <= 0) {
            System.out.println("Book ID must be positive!");
            return;
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println(
                "Book title and author cannot be empty!"
            );
            return;
        }

        Book book = new Book(id, title, author);
        library.addBook(book);
    }

    // 3. Search book
    private static void searchBook() {

        System.out.println("\n----- SEARCH BOOK -----");
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Book Title");

        int option = readInteger("Select search option: ");

        if (option == 1) {

            int id = readInteger("Enter Book ID: ");
            library.searchBook(id);

        } else if (option == 2) {

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine().trim();

            if (title.isEmpty()) {
                System.out.println("Title cannot be empty!");
                return;
            }

            library.searchBook(title);

        } else {

            System.out.println("Invalid search option!");
        }
    }

    // 4. Issue book
    private static void issueBook() {

        System.out.println("\n----- ISSUE BOOK -----");

        int id = readInteger("Enter Book ID to issue: ");

        library.issueBook(id);
    }

    // 5. Return book
    private static void returnBook() {

        System.out.println("\n----- RETURN BOOK -----");

        int id = readInteger("Enter Book ID to return: ");

        library.returnBook(id);
    }

    // 6. Remove book
    private static void removeBook() {

        System.out.println("\n----- REMOVE BOOK -----");

        int id = readInteger("Enter Book ID to remove: ");

        library.removeBook(id);
    }
}
