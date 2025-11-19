import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManager {

    private ArrayList<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private final String FILE_NAME = "books.txt";

    public void start() {
        while (true) {

            System.out.println("\nLibrary Book Inventory System");
            System.out.println("1. Add a Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Save Books to File");
            System.out.println("6. Load Books From File");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: searchBook(); break;
                case 4: deleteBook(); break;
                case 5: saveBooksToFile(); break;
                case 6: loadBooksFromFile(); break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice. Try Again.");
            }
        }
    }

    public void addBook() {
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        books.add(new Book(title, author, isbn));
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nBook Inventory:");
        for (Book book : books) {
            book.displayBook();
        }
    }

    public void searchBook() {
        System.out.print("Enter title or author to search: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword) ||
                book.getAuthor().toLowerCase().contains(keyword)) {

                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found with that keyword.");
        }
    }

    public void deleteBook() {
        System.out.print("Enter ISBN of book to delete: ");
        String isbn = scanner.nextLine();

        boolean removed = books.removeIf(book -> book.getISBN().equalsIgnoreCase(isbn));

        if (removed) {
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found with that ISBN.");
        }
    }

    private void saveBooksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Book book : books) {
                writer.write(book.getTitle() + "," +
                             book.getAuthor() + "," +
                             book.getISBN());
                writer.newLine();
            }

            System.out.println("Books saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    private void loadBooksFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No file found. Nothing to load.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 3) {
                    books.add(new Book(parts[0], parts[1], parts[2]));
                }
            }

            System.out.println("Books loaded from file successfully.");

        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }
}
