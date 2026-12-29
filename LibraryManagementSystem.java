import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LibraryManagementSystem {
    static class Book {
        final int id;
        final String title;
        final String author;
        boolean borrowed;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            return id + " | " + title + " | " + author + " | "
                    + (borrowed ? "Borrowed" : "Available");
        }
    }

    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private int nextId = 1;

    int addBook(String title, String author) {
        if (title.trim().isEmpty() || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Title and author are required.");
        }
        int id = nextId++;
        books.put(id, new Book(id, title.trim(), author.trim()));
        return id;
    }

    String borrowBook(int id) {
        Book book = books.get(id);
        if (book == null) return "Book not found.";
        if (book.borrowed) return "Book is already borrowed.";
        book.borrowed = true;
        return "Book borrowed.";
    }

    String returnBook(int id) {
        Book book = books.get(id);
        if (book == null) return "Book not found.";
        if (!book.borrowed) return "Book is already available.";
        book.borrowed = false;
        return "Book returned.";
    }

    void listBooks(String query) {
        boolean found = false;
        String term = query.toLowerCase(java.util.Locale.ROOT);
        for (Book book : books.values()) {
            if ((book.title + " " + book.author)
                    .toLowerCase(java.util.Locale.ROOT).contains(term)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books.");
    }

    void run(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add book\n2. List books\n3. Search books");
            System.out.println("4. Borrow book\n5. Return book\n6. Exit");
            System.out.print("Choice: ");
            if (!scanner.hasNextLine()) return;
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Title: ");
                        if (!scanner.hasNextLine()) return;
                        String title = scanner.nextLine();
                        System.out.print("Author: ");
                        if (!scanner.hasNextLine()) return;
                        System.out.println("Added book #" + addBook(title, scanner.nextLine()));
                        break;
                    case "2":
                        listBooks("");
                        break;
                    case "3":
                        System.out.print("Search title or author: ");
                        if (!scanner.hasNextLine()) return;
                        listBooks(scanner.nextLine().trim());
                        break;
                    case "4":
                    case "5":
                        System.out.print("Book ID: ");
                        if (!scanner.hasNextLine()) return;
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
                        System.out.println(choice.equals("4") ? borrowBook(id) : returnBook(id));
                        break;
                    case "6":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Choose an option from 1 to 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer ID.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new LibraryManagementSystem().run(scanner);
        }
    }
}
