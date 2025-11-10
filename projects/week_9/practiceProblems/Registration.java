class ContactInfo implements Cloneable {
    String email;
    String phone;

    public ContactInfo(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }

    @Override
    public String toString() {
        return "Email: " + email + ", Phone: " + phone;
    }
}

class Student implements Cloneable {
    String id;
    String name;
    ContactInfo contact;

    public Student(String id, String name, ContactInfo contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    // Shallow copy
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    // Deep copy
    protected Student deepClone() throws CloneNotSupportedException {
        Student s = (Student) super.clone();
        s.contact = (ContactInfo) contact.clone();
        return s;
    }

    @Override
    public String toString() {
        return id + " - " + name + " | " + contact;
    }
}

public class Registration {
    public static void main(String[] args) throws CloneNotSupportedException {
        ContactInfo c1 = new ContactInfo("john@mail.com", "1234567890");
        Student s1 = new Student("S001", "John", c1);

        Student shallow = (Student) s1.clone();
        Student deep = s1.deepClone();

        s1.contact.email = "changed@mail.com";

        System.out.println("Original: " + s1);
        System.out.println("Shallow Copy: " + shallow);
        System.out.println("Deep Copy: " + deep);
    }
}
