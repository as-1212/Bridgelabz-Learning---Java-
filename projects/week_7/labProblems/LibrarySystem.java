class LibraryUser {
    void access() { System.out.println("General library access granted"); }
}
class Student extends LibraryUser {
    void access() { System.out.println("Student: Borrow books and use computers"); }
}
class Faculty extends LibraryUser {
    void access() { System.out.println("Faculty: Reserve books and access databases"); }
}
class Guest extends LibraryUser {
    void access() { System.out.println("Guest: Browse books only"); }
}
public class LibrarySystem {
    public static void main(String[] args) {
        LibraryUser u1 = new Student();
        LibraryUser u2 = new Faculty();
        LibraryUser u3 = new Guest();
        u1.access(); u2.access(); u3.access();
    }
}
