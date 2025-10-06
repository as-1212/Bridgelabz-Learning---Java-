import java.util.Scanner;

class Subject {
    String subjectCode;
    String subjectName;
    int credits;
    String instructor;

    public Subject(String subjectCode, String subjectName, int credits, String instructor) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.instructor = instructor;
    }
}

class Student {
    String studentId;
    String studentName;
    String className;
    String[] subjects;
    double[][] marks;
    double gpa;
    static int totalStudents = 0;
    static String schoolName = "Sunrise Public School";
    static String[] gradingScale = {"A","B","C","D","F"};
    static double passPercentage = 40.0;

    public Student(String studentId, String studentName, String className, String[] subjects) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.className = className;
        this.subjects = Arrays.copyOf(subjects, subjects.length);
        this.marks = new double[subjects.length][1];
        this.gpa = 0.0;
        totalStudents++;
    }

    public void addMarks(String subject, double mark) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equalsIgnoreCase(subject)) {
                marks[i][0] = mark;
                return;
            }
        }
    }

    public void calculateGPA() {
        double totalPercent = 0;
        int totalCredits = subjects.length;
        for (int i = 0; i < subjects.length; i++) {
            double percent = marks[i][0];
            totalPercent += percent;
        }
        double avgPercent = totalPercent / totalCredits;
        if (avgPercent >= 85) gpa = 4.0;
        else if (avgPercent >= 70) gpa = 3.0;
        else if (avgPercent >= 55) gpa = 2.0;
        else if (avgPercent >= passPercentage) gpa = 1.0;
        else gpa = 0.0;
    }

    public String gradeForPercent(double p) {
        if (p >= 85) return "A";
        if (p >= 70) return "B";
        if (p >= 55) return "C";
        if (p >= passPercentage) return "D";
        return "F";
    }

    public void generateReportCard() {
        calculateGPA();
        System.out.println("Report Card - " + studentName + " (" + studentId + ")");
        System.out.println("Class: " + className);
        for (int i = 0; i < subjects.length; i++) {
            double p = marks[i][0];
            System.out.println(subjects[i] + " : " + p + " % | Grade: " + gradeForPercent(p));
        }
        System.out.println("GPA: " + gpa);
        System.out.println("---------------------------");
    }

    public boolean checkPromotionEligibility() {
        for (int i = 0; i < subjects.length; i++) {
            if (marks[i][0] < passPercentage) return false;
        }
        return true;
    }

    public static void setGradingScale(String[] scale) {
        gradingScale = Arrays.copyOf(scale, scale.length);
    }

    public static double calculateClassAverage(Student[] students) {
        double total = 0;
        int n = 0;
        for (Student s : students) {
            if (s != null) {
                s.calculateGPA();
                total += s.gpa;
                n++;
            }
        }
        if (n == 0) return 0.0;
        return total / n;
    }

    public static Student[] getTopPerformers(Student[] students, int count) {
        List<Student> list = new ArrayList<>();
        for (Student s : students) if (s != null) { s.calculateGPA(); list.add(s); }
        list.sort((a,b) -> Double.compare(b.gpa, a.gpa));
        Student[] top = new Student[Math.min(count, list.size())];
        for (int i = 0; i < top.length; i++) top[i] = list.get(i);
        return top;
    }

    public static void generateSchoolReport(Student[] students) {
        System.out.println("School Report - " + schoolName);
        System.out.println("Total Students: " + totalStudents);
        System.out.println("Class Average GPA: " + String.format("%.2f", calculateClassAverage(students)));
        Student[] top = getTopPerformers(students, 3);
        System.out.println("Top Performers:");
        for (Student s : top) System.out.println(s.studentId + " | " + s.studentName + " | GPA: " + s.gpa);
        System.out.println("---------------------------");
    }
}

public class StudentGrades {
    public static void main(String[] args) {
        Subject sub1 = new Subject("S101", "Mathematics", 4, "Mr. Rao");
        Subject sub2 = new Subject("S102", "Physics", 4, "Ms. Iyer");
        Subject sub3 = new Subject("S103", "Chemistry", 4, "Mr. Singh");
        String[] subjects = {sub1.subjectName, sub2.subjectName, sub3.subjectName};

        Student s1 = new Student("ST001", "Ananya", "10A", subjects);
        Student s2 = new Student("ST002", "Rohit", "10A", subjects);
        Student s3 = new Student("ST003", "Meera", "10A", subjects);

        s1.addMarks("Mathematics", 92);
        s1.addMarks("Physics", 85);
        s1.addMarks("Chemistry", 78);

        s2.addMarks("Mathematics", 68);
        s2.addMarks("Physics", 74);
        s2.addMarks("Chemistry", 59);

        s3.addMarks("Mathematics", 48);
        s3.addMarks("Physics", 52);
        s3.addMarks("Chemistry", 45);

        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (Student s : students) s.generateReportCard();

        System.out.println("Promotion Eligibility:");
        for (Student s : students) System.out.println(s.studentId + " | " + s.studentName + " : " + (s.checkPromotionEligibility() ? "Promoted" : "Not Promoted"));
        System.out.println("---------------------------");

        Student.generateSchoolReport(students);
    }
}
