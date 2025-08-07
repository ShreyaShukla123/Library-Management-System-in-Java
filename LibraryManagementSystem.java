import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;
    String issuedTo;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedTo = "";
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(int id, String title, String author) {
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    public void searchBookById(int id) {
        for (Book book : books) {
            if (book.id == id) {
                displayBook(book);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                displayBook(book);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void issueBook(int id, String studentName) {
        for (Book book : books) {
            if (book.id == id) {
                if (!book.isIssued) {
                    book.isIssued = true;
                    book.issuedTo = studentName;
                    System.out.println("Book issued to " + studentName + ".");
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(int id) {
        for (Book book : books) {
            if (book.id == id) {
                if (book.isIssued) {
                    book.isIssued = false;
                    book.issuedTo = "";
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void listAllBooks() {
        books.sort(Comparator.comparing(book -> book.title.toLowerCase()));

        for (Book book : books) {
            displayBook(book);
        }
    }

    public void deleteBook(int id) {
        boolean removed = books.removeIf(book -> book.id == id);
        if (removed) {
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private void displayBook(Book book) {
        System.out.print("ID: " + book.id + ", Title: " + book.title + ", Author: " + book.author);
        System.out.print(", Status: " + (book.isIssued ? "Issued" : "Available"));
        if (book.isIssued) {
            System.out.print(", Issued to: " + book.issuedTo);
        }
        System.out.println();
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Search Book by ID");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List All Books");
            System.out.println("7. Delete Book");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            int id;
            String title, author, studentName;

            switch (choice) {
                case 1:
                    System.out.print("Enter book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter book title: ");
                    title = sc.nextLine();
                    System.out.print("Enter book author: ");
                    author = sc.nextLine();
                    library.addBook(id, title, author);
                    break;

                case 2:
                    System.out.print("Enter book ID: ");
                    id = sc.nextInt();
                    library.searchBookById(id);
                    break;

                case 3:
                    System.out.print("Enter book title: ");
                    title = sc.nextLine();
                    library.searchBookByTitle(title);
                    break;

                case 4:
                    System.out.print("Enter book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    studentName = sc.nextLine();
                    library.issueBook(id, studentName);
                    break;

                case 5:
                    System.out.print("Enter book ID: ");
                    id = sc.nextInt();
                    library.returnBook(id);
                    break;

                case 6:
                    library.listAllBooks();
                    break;

                case 7:
                    System.out.print("Enter book ID: ");
                    id = sc.nextInt();
                    library.deleteBook(id);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
