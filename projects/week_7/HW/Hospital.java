class MedicalStaff {
    void work() { 
        System.out.println("General hospital staff duties"); 
    }
}
class Doctor extends MedicalStaff {
    void work() { 
        System.out.println("Doctor: Diagnose, prescribe, perform surgeries"); 
    }
}
class Nurse extends MedicalStaff {
    void work() { 
        System.out.println("Nurse: Administer medicine, monitor patients"); 
    }
}
class Technician extends MedicalStaff {
    void work() { 
        System.out.println("Technician: Operate equipment, run tests"); 
    }
}
class Administrator extends MedicalStaff {
    void work() { 
        System.out.println("Administrator: Schedule appointments, manage records"); 
    }
}
public class Hospital {
    public static void main(String[] args) {
        MedicalStaff s1 = new Doctor();
        MedicalStaff s2 = new Nurse();
        MedicalStaff s3 = new Technician();
        MedicalStaff s4 = new Administrator();
        s1.work(); s2.work(); s3.work(); s4.work();
    }
}
