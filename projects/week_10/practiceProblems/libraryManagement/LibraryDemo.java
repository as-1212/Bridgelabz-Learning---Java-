// File: LibraryDemo.java
public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library("Central City");

        Book b1 = new Book("The Alchemist", "Paulo Coelho", "1111");
        Book b2 = new Book("1984", "George Orwell", "2222");
        Book b3 = new Book("To Kill a Mockingbird", "Harper Lee", "3333");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        lib.showBooks();

        Member m1 = new Member("Ravi");
        m1.borrowBook(b1);
        m1.borrowBook(b3);
        m1.showBorrowedBooks();
    }
}
