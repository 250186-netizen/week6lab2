import java.util.ArrayList;
import java.util.List;


class Person {
    protected String name;
    protected String id;
    protected int age;

    public Person(String name, String id, int age) {
        this.name = name;
        this.id   = id;
        this.age  = age;
    }

    public void displayInfo() {
        System.out.println("  Name : " + name);
        System.out.println("  ID   : " + id);
        System.out.println("  Age  : " + age);
    }
}

class Librarian extends Person {

    private List<String> catalog;

    public Librarian(String name, String id, int age, List<String> catalog) {
        super(name, id, age);
        this.catalog = catalog;
    }

    public void addBook(String bookTitle) {
        catalog.add(bookTitle);
        System.out.println(" Book added      : \"" + bookTitle + "\"");
    }

    public void removeBook(String bookTitle) {
        if (catalog.remove(bookTitle)) {
            System.out.println(" Book removed    : \"" + bookTitle + "\"");
        } else {
            System.out.println(" Book not found  : \"" + bookTitle + "\"");
        }
    }

    public void issueBook(String bookTitle, Member member) {
        if (catalog.contains(bookTitle)) {
            catalog.remove(bookTitle);
            member.getBorrowedBooks().add(bookTitle);
            System.out.println(" Book issued     : \"" + bookTitle
                    + "\"  Member: " + member.name);
        } else {
            System.out.println(" Cannot issue    : \"" + bookTitle
                    + "\" (not in catalog)");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Librarian Info ===");
        super.displayInfo();
        System.out.println("  Role : Librarian");
    }
}

class Member extends Person {

    private List<String> borrowedBooks = new ArrayList<>();
    private List<String> catalog;

    public Member(String name, String id, int age, List<String> catalog) {
        super(name, id, age);
        this.catalog = catalog;
    }

    public void borrowBook(String bookTitle) {
        if (catalog.contains(bookTitle)) {
            catalog.remove(bookTitle);
            borrowedBooks.add(bookTitle);
            System.out.println(" Book borrowed   : \"" + bookTitle
                    + "\" by " + name);
        } else {
            System.out.println(" Book unavailable: \"" + bookTitle + "\"");
        }
    }

    public void returnBook(String bookTitle) {
        if (borrowedBooks.remove(bookTitle)) {
            catalog.add(bookTitle);
            System.out.println(" Book returned   : \"" + bookTitle
                    + "\" by " + name);
        } else {
            System.out.println(" You didn't borrow: \"" + bookTitle + "\"");
        }
    }

    public void viewBorrowedBooks() {
        System.out.println(" Books borrowed by " + name + ":");
        if (borrowedBooks.isEmpty()) {
            System.out.println("            (none)");
        } else {
            for (String b : borrowedBooks) {
                System.out.println("             " + b);
            }
        }
    }

    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Member Info ===");
        super.displayInfo();
        System.out.println("  Role : Member");
    }
}

class Guest extends Person {

    private List<String> catalog;

    public Guest(String name, String id, int age, List<String> catalog) {
        super(name, id, age);
        this.catalog = catalog;
    }

    public void viewCatalog() {
        System.out.println(" Library Catalog:");
        if (catalog.isEmpty()) {
            System.out.println("            (no books available)");
        } else {
            for (String book : catalog) {
                System.out.println("            • " + book);
            }
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Guest Info ===");
        super.displayInfo();
        System.out.println("  Role : Guest");
    }
}


public class LibraryManagementSystem {

    public static void main(String[] args) {

        List<String> libraryCatalog = new ArrayList<>();

        Librarian librarian = new Librarian("Alice Johnson", "LIB-001", 40, libraryCatalog);
        Member    member    = new Member   ("Bob Smith",     "MEM-101", 25, libraryCatalog);
        Guest     guest     = new Guest    ("Carol White",   "GST-001", 17, libraryCatalog);

        librarian.displayInfo();
        member.displayInfo();
        guest.displayInfo();

        System.out.println("\n══════════ LIBRARIAN ACTIONS ══════════");
        librarian.addBook("The Great Gatsby");
        librarian.addBook("To Kill a Mockingbird");
        librarian.addBook("1984");
        librarian.addBook("Pride and Prejudice");
        librarian.addBook("The Hobbit");
        librarian.removeBook("Pride and Prejudice");
        librarian.removeBook("Unknown Book");

        System.out.println("\n══════════ GUEST VIEWS CATALOG ════════");
        guest.viewCatalog();

        System.out.println("\n══════════ MEMBER ACTIONS ═════════════");
        member.borrowBook("1984");
        member.borrowBook("The Hobbit");
        member.borrowBook("The Hobbit");
        member.viewBorrowedBooks();
        member.returnBook("1984");
        member.returnBook("Moby Dick");

        System.out.println("\n══════════ LIBRARIAN ISSUES A BOOK ════");
        librarian.issueBook("The Great Gatsby", member);
        librarian.issueBook("Unknown Title",    member);

        System.out.println("\n══════════ FINAL STATE ═════════════════");
        System.out.println("Catalog after all operations:");
        guest.viewCatalog();
        System.out.println();
        member.viewBorrowedBooks();
    }
}