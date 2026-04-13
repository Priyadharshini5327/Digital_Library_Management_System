import java.util.*;

// Book class
class Book {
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

    void display() {
        System.out.println(id + " | " + title + " | " + author + " | Issued: " + isIssued);
    }
}

// Library class
class Library {
    List<Book> books = new ArrayList<>();

    // Add book (Admin)
    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // View books
    void viewBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    // Search book
    Book searchBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                return b;
            }
        }
        return null;
    }

    // Issue book (User)
    void issueBook(int id) {
        Book b = searchBook(id);
        if (b != null && !b.isIssued) {
            b.isIssued = true;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available.");
        }
    }

    // Return book (User)
    void returnBook(int id) {
        Book b = searchBook(id);
        if (b != null && b.isIssued) {
            b.isIssued = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid return.");
        }
    }

    // Delete book (Admin)
    void deleteBook(int id) {
        books.removeIf(b -> b.id == id);
        System.out.println("Book deleted.");
    }
}

// Main class
public class DigitalLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n1. Admin\n2. User\n3. Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1: // Admin
                    System.out.println("1. Add Book\n2. Delete Book\n3. View Books");
                    int adminChoice = sc.nextInt();

                    if (adminChoice == 1) {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        lib.addBook(new Book(id, title, author));

                    } else if (adminChoice == 2) {
                        System.out.print("Enter Book ID to delete: ");
                        int id = sc.nextInt();
                        lib.deleteBook(id);

                    } else if (adminChoice == 3) {
                        lib.viewBooks();
                    }
                    break;

                case 2: // User
                    System.out.println("1. View Books\n2. Issue Book\n3. Return Book");
                    int userChoice = sc.nextInt();

                    if (userChoice == 1) {
                        lib.viewBooks();

                    } else if (userChoice == 2) {
                        System.out.print("Enter Book ID to issue: ");
                        int id = sc.nextInt();
                        lib.issueBook(id);

                    } else if (userChoice == 3) {
                        System.out.print("Enter Book ID to return: ");
                        int id = sc.nextInt();
                        lib.returnBook(id);
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}