// TOPIC 4 - Hospital Management System (Use Case Simulation)

class Admin {
    void manageAppointments() {
        System.out.println("Admin manages doctor and patient appointments.");
    }
}

class Doctor {
    void updateRecords() {
        System.out.println("Doctor updates patient medical records.");
    }
}

class Patient {
    void generateBill() {
        System.out.println("Patient requests for bill generation.");
    }
}

public class HospitalUseCase {
    public static void main(String[] args) {
        Admin admin = new Admin();
        Doctor doctor = new Doctor();
        Patient patient = new Patient();

        admin.manageAppointments();
        doctor.updateRecords();
        patient.generateBill();
    }
}
