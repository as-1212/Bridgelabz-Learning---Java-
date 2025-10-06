class Course {
    String title;
    Course(String t) { 
        title = t; 
    }
    void progress() { S
        ystem.out.println(title + " general progress"); 
    }
}
class VideoCourse extends Course {
    VideoCourse(String t) { 
        super(t); 
    }
    void progress() { 
        System.out.println(title + ": 70% complete, 20 hrs watched"); 
    }
}
class InteractiveCourse extends Course {
    InteractiveCourse(String t) { 
        super(t); 
    }
    void progress() { 
        System.out.println(title + ": Quiz avg 85%, 3 projects done"); 
    }
}
class ReadingCourse extends Course {
    ReadingCourse(String t) { 
        super(t); 
    }
    void progress() { 
        System.out.println(title + ": 120 pages read, 15 notes taken"); 
    }
}
class CertificationCourse extends Course {
    CertificationCourse(String t) { 
        super(t); 
    }
    void progress() { 
        System.out.println(title + ": 2 exam attempts, Certified"); 
    }
}
public class LearningPlatform {
    public static void main(String[] args) {
        Course[] courses = {
            new VideoCourse("Java Basics"),
            new InteractiveCourse("Data Structures"),
            new ReadingCourse("Algorithms"),
            new CertificationCourse("Cloud Fundamentals")
        };
        for (Course c : courses) c.progress();
    }
}
