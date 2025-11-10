// LAB PROBLEM 2 - Object Diagram: Student–Teacher

class Teacher {
    String name;
    Student[] students = new Student[2];

    Teacher(String name) {
        this.name = name;
    }

    void assignStudents(Student s1, Student s2) {
        students[0] = s1;
        students[1] = s2;
    }

    void showGuidance() {
        System.out.println(name + " guides: " + students[0].name + ", " + students[1].name);
    }
}

class Student {
    String name;
    Student(String name) { this.name = name; }
}

public class ObjectDiagramDemo {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Dr. Meena");
        Teacher t2 = new Teacher("Mr. Raj");

        Student s1 = new Student("Karthik");
        Student s2 = new Student("Aisha");
        Student s3 = new Student("Rohit");
        Student s4 = new Student("Sara");

        t1.assignStudents(s1, s2);
        t2.assignStudents(s3, s4);

        t1.showGuidance();
        t2.showGuidance();
    }
}
