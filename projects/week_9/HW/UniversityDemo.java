
class University {
    private String universityName = "ABC University";

    class Department {
        void displayDept() {
            System.out.println("Department belongs to " + universityName);
        }
    }

    static class ExamCell {
        static void conductExam() {
            System.out.println("ExamCell is conducting semester exams.");
        }
    }
}

public class UniversityDemo {
    public static void main(String[] args) {
        University uni = new University();
        University.Department dept = uni.new Department();
        dept.displayDept();

        University.ExamCell.conductExam();
    }
}
