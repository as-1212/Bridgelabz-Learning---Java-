import java.util.Scanner;

class Book {
    String bookId;
    String title;
    String author;
    boolean isAvailable;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
}

class Member {
    String memberId;
    String name;
    List<Book> borrowedBooks;
    Map<String, Integer> dueDays;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.dueDays = new HashMap<>();
    }

    public void borrowBook(Book book, int days) {
        if (book.isAvailable) {
            borrowedBooks.add(book);
            dueDays.put(book.bookId, days);
            book.isAvailable = false;
            System.out.println(name + " borrowed " + book.title + " for " + days + " days.");
        } else {
            System.out.println(book.title + " is not available.");
        }
    }

    public void returnBook(Book book, int actualDays) {
        if (borrowedBooks.contains(book)) {
            int due = dueDays.get(book.bookId);
            borrowedBooks.remove(book);
            dueDays.remove(book.bookId);
            book.isAvailable = true;
            int fine = calculateFine(actualDays, due);
            System.out.println(name + " returned " + book.title + ". Fine: Rs." + fine);
        } else {
            System.out.println(name + " did not borrow this book.");
        }
    }

    public int calculateFine(int actualDays, int dueDays) {
        if (actualDays <= dueDays) return 0;
        int delay = actualDays - dueDays;
        return delay * 10;
    }
}

class Library {
    List<Book> books;
    List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void showAvailableBooks() {
        System.out.println("Available Books:");
        for (Book b : books) {
            if (b.isAvailable) {
                System.out.println(b.bookId + " | " + b.title + " by " + b.author);
            }
        }
        System.out.println("--------------------");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("B001", "Java Programming", "James Gosling");
        Book b2 = new Book("B002", "C++ Basics", "Bjarne Stroustrup");
        Book b3 = new Book("B003", "Python for All", "Guido van Rossum");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        Member m1 = new Member("M101", "Ananya");
        Member m2 = new Member("M102", "Rohit");

        lib.registerMember(m1);
        lib.registerMember(m2);

        lib.showAvailableBooks();

        m1.borrowBook(b1, 7);
        m2.borrowBook(b2, 5);

        lib.showAvailableBooks();

        m1.returnBook(b1, 9);
        m2.returnBook(b2, 4);

        lib.showAvailableBooks();
    }
}
