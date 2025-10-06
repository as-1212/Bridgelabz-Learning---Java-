import java.util.Scanner;
class Book {
    String title, author, isbn;
    boolean isAvailable;

    Book() {
        this.title = "";
        this.author = "";
        this.isbn = "";
        this.isAvailable = true;
    }
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isbn = "N/A";
        this.isAvailable = true;
    }
    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }
    void borrowBook() { isAvailable = false; }
    void returnBook() { isAvailable = true; }
    void displayBookInfo() {
        System.out.println("Title: " + title + " | Author: " + author + " | ISBN: " + isbn + " | Available: " + isAvailable);
    }
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java Basics", "James");
        Book b3 = new Book("Python Guide", "Guido", "ISBN123");
        b2.borrowBook();
        b2.displayBookInfo();
        b2.returnBook();
        b2.displayBookInfo();
        b3.displayBookInfo();
    }
}
