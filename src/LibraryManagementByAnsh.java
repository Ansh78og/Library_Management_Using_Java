import java.util.*;
import java.time.LocalDate;

public class LibraryManagementByAnsh {
    static class Book {
        int id;
        String title;
        String author;
        boolean isIssued;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }

        @Override
        public String toString() {
            return id + " | " + title + " | " + author + " | " + (isIssued ? "Issued" : "Available");
        }
    }

    static class Borrower {
        int id;
        String name;

        Borrower(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return id + " | " + name;
        }
    }

    static class Transaction {
        int bookId;
        int borrowerId;
        LocalDate issueDate;
        LocalDate returnDate;

        Transaction(int bookId, int borrowerId) {
            this.bookId = bookId;
            this.borrowerId = borrowerId;
            this.issueDate = LocalDate.now();
        }

        void returnBook() {
            this.returnDate = LocalDate.now();
        }

        @Override
        public String toString() {
            return "Book ID: " + bookId +
                    " | Borrower ID: " + borrowerId +
                    " | Issued: " + issueDate +
                    (returnDate != null ? " | Returned: " + returnDate : " | Not Returned");
        }
    }

    static List<Book> books = new ArrayList<>();
    static List<Borrower> borrowers = new ArrayList<>();
    static List<Transaction> transactions = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    static void viewBooks() {
        if (books.isEmpty()) System.out.println("No books available.");
        else books.forEach(System.out::println);
    }

    static void addBorrower() {
        System.out.print("Enter Borrower ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Borrower Name: ");
        String name = sc.nextLine();

        borrowers.add(new Borrower(id, name));
        System.out.println("Borrower added successfully!");
    }

    static void viewBorrowers() {
        if (borrowers.isEmpty()) System.out.println("No borrowers found.");
        else borrowers.forEach(System.out::println);
    }

    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int bookId = sc.nextInt();
        System.out.print("Enter Borrower ID: ");
        int borrowerId = sc.nextInt();

        Book book = findBook(bookId);
        Borrower borrower = findBorrower(borrowerId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (borrower == null) {
            System.out.println("Borrower not found.");
            return;
        }
        if (book.isIssued) {
            System.out.println("Book already issued.");
            return;
        }

        book.isIssued = true;
        transactions.add(new Transaction(bookId, borrowerId));
        System.out.println("Book issued successfully to " + borrower.name);
    }

    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int bookId = sc.nextInt();

        Book book = findBook(bookId);
        if (book == null || !book.isIssued) {
            System.out.println("Book not issued or not found.");
            return;
        }

        for (Transaction t : transactions) {
            if (t.bookId == bookId && t.returnDate == null) {
                t.returnBook();
                book.isIssued = false;
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Transaction not found.");
    }

    static void viewTransactions() {
        if (transactions.isEmpty()) System.out.println("No transactions yet.");
        else transactions.forEach(System.out::println);
    }

    static Book findBook(int id) {
        for (Book b : books) if (b.id == id) return b;
        return null;
    }

    static Borrower findBorrower(int id) {
        for (Borrower b : borrowers) if (b.id == id) return b;
        return null;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Borrower");
            System.out.println("4. View Borrowers");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Transactions");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> addBorrower();
                case 4 -> viewBorrowers();
                case 5 -> issueBook();
                case 6 -> returnBook();
                case 7 -> viewTransactions();
                case 8 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
