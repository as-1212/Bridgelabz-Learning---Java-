// LAB PROBLEM 1 - Library System (Class Diagram to Code)

import java.util.*;

class Book {
    private int bookID;
    private String title;
    private String author;
    private boolean available = true;

    public Book(int bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
    }

    public void issueBook() {
        if (available) {
            available = false;
            System.out.println(title + " issued successfully.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public void returnBook() {
        available = true;
        System.out.println(title + " returned successfully.");
    }

    public String getTitle() {
        return title;
    }
}

class Member {
    private int memberID;
    private String name;
    private String membershipType;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Member(int memberID, String name, String membershipType) {
        this.memberID = memberID;
        this.name = name;
        this.membershipType = membershipType;
    }

    public void borrowBook(Book b) {
        borrowedBooks.add(b);
        b.issueBook();
    }

    public void returnBook(Book b) {
        borrowedBooks.remove(b);
        b.returnBook();
    }
}

class Librarian {
    private int librarianID;
    private String name;

    public Librarian(int librarianID, String name) {
        this.librarianID = librarianID;
        this.name = name;
    }

    public void addBook(Book b) {
        System.out.println("Book added: " + b.getTitle());
    }

    public void manageMember(Member m) {
        System.out.println("Managing member: " + m);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Librarian librarian = new Librarian(101, "Mr. Sharma");
        Book book1 = new Book(1, "Java Basics", "James Gosling");
        Book book2 = new Book(2, "OOP Concepts", "Grady Booch");
        Member member = new Member(201, "Karthik", "Gold");

        librarian.addBook(book1);
        member.borrowBook(book1);
        member.returnBook(book1);
    }
}
