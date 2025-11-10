
import java.util.*;

class Book implements Cloneable {
    String title;

    public Book(String title) {
        this.title = title;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return title;
    }
}

class Library implements Cloneable {
    List<Book> books = new ArrayList<>();

    @Override
    protected Object clone() throws CloneNotSupportedException {
        // Shallow copy
        return super.clone();
    }

    protected Library deepClone() throws CloneNotSupportedException {
        Library copy = new Library();
        for (Book b : books) {
            copy.books.add((Book) b.clone());
        }
        return copy;
    }

    @Override
    public String toString() {
        return books.toString();
    }
}

public class LibraryCloneDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        Library lib1 = new Library();
        lib1.books.add(new Book("Java"));
        lib1.books.add(new Book("Python"));

        Library shallow = (Library) lib1.clone();
        Library deep = lib1.deepClone();

        // Modify shallow copy
        shallow.books.get(0).title = "C++";

        System.out.println("Original Library: " + lib1);
        System.out.println("Shallow Clone: " + shallow);
        System.out.println("Deep Clone: " + deep);
    }
}
