import java.util.Scanner;
public class Book {
    private String bookId, title, author;
    private boolean isAvailable;
    private static int totalBooks = 0, availableBooks = 0;
    private static int counter = 1;

    public Book(String title, String author) {
        this.bookId = "B" + counter++;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        totalBooks++;
        availableBooks++;
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            availableBooks--;
        } else System.out.println(title + " is not available.");
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            availableBooks++;
        }
    }

    public void displayBookInfo() {
        System.out.println(bookId + " | " + title + " by " + author + " | Available: " + isAvailable);
    }

    public boolean getAvailability() {
        return isAvailable;
    }

    public String getBookId() {
        return bookId;
    }
}

class Member {
    private String memberId, memberName;
    private String[] booksIssued;
    private int bookCount;
    private static int counter = 1;

    public Member(String name) {
        this.memberId = "M" + counter++;
        this.memberName = name;
        this.booksIssued = new String[5];
        this.bookCount = 0;
    }

    public void borrowBook(Book book) {
        if (book.getAvailability() && bookCount < 5) {
            book.issueBook();
            booksIssued[bookCount++] = book.getBookId();
            System.out.println(memberName + " borrowed " + book.getBookId());
        } else {
            System.out.println("Cannot borrow book!");
        }
    }

    public void returnBook(String bookId, Book[] books) {
        for (int i = 0; i < bookCount; i++) {
            if (booksIssued[i].equals(bookId)) {
                for (Book b : books) {
                    if (b.getBookId().equals(bookId)) {
                        b.returnBook();
                        System.out.println(memberName + " returned " + bookId);
                    }
                }
                booksIssued[i] = booksIssued[bookCount - 1];
                booksIssued[--bookCount] = null;
                return;
            }
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Book[] books = {new Book("Java Basics", "James"), new Book("C++ Guide", "Bjarne")};
        Member m1 = new Member("Alice");

        books[0].displayBookInfo();
        m1.borrowBook(books[0]);
        books[0].displayBookInfo();

        m1.returnBook("B1", books);
        books[0].displayBookInfo();
    }
}
