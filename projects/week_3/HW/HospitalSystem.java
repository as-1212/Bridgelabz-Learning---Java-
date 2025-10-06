import java.util.Scanner;

class Patient {
    String patientId;
    String patientName;
    int age;
    String gender;
    String contactInfo;
    List<String> medicalHistory;
    List<String> currentTreatments;
    static int totalPatients = 0;

    public Patient(String id, String name, int age, String gender, String contact) {
        this.patientId = id;
        this.patientName = name;
        this.age = age;
        this.gender = gender;
        this.contactInfo = contact;
        this.medicalHistory = new ArrayList<>();
        this.currentTreatments = new ArrayList<>();
        totalPatients++;
    }

    public void addHistory(String entry) { medicalHistory.add(entry); }
    public void addTreatment(String t) { currentTreatments.add(t); }
    public void dischargeAll() { currentTreatments.clear(); }
    public String toString() { return patientId + " | " + patientName + " | Age:" + age + " | " + gender + " | " + contactInfo; }
}

class Doctor {
    String doctorId;
    String doctorName;
    String specialization;
    List<String> availableSlots;
    int patientsHandled;
    double consultationFee;

    public Doctor(String id, String name, String spec, double fee) {
        this.doctorId = id;
        this.doctorName = name;
        this.specialization = spec;
        this.consultationFee = fee;
        this.availableSlots = new ArrayList<>();
        this.patientsHandled = 0;
    }

    public void addSlot(String slot) { availableSlots.add(slot); }
    public boolean bookSlot(String slot) { return availableSlots.remove(slot); }
    public String toString() { return doctorId + " | " + doctorName + " | " + specialization + " | Fee: Rs." + consultationFee; }
}

class Appointment {
    String appointmentId;
    Patient patient;
    Doctor doctor;
    String appointmentDate;
    String appointmentTime;
    String status;
    double amount;
    static int totalAppointments = 0;
    static String hospitalName = "City Care Hospital";
    static double totalRevenue = 0.0;

    public Appointment(String appointmentId, Patient patient, Doctor doctor, String date, String time) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = date;
        this.appointmentTime = time;
        this.status = "Scheduled";
        this.amount = doctor.consultationFee;
        totalAppointments++;
        totalRevenue += amount;
    }

    public void cancel() { if (status.equals("Scheduled")) { status = "Cancelled"; totalAppointments--; totalRevenue -= amount; } }
    public double generateBill() { return amount; }
    public String toString() { return appointmentId + " | " + patient.patientName + " | Dr." + doctor.doctorName + " | " + appointmentDate + " " + appointmentTime + " | " + status + " | Bill: Rs." + amount; }

    static void generateHospitalReport(List<Doctor> doctors, List<Patient> patients, List<Appointment> appointments) {
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Total Patients: " + Patient.totalPatients);
        System.out.println("Total Appointments: " + totalAppointments);
        System.out.println("Total Revenue: Rs." + totalRevenue);
        System.out.println("Doctor Utilization:");
        for (Doctor d : doctors) System.out.println(d.doctorId + " | " + d.doctorName + " | Slots left: " + d.availableSlots.size());
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        List<Doctor> doctors = new ArrayList<>();
        List<Patient> patients = new ArrayList<>();
        List<Appointment> appointments = new ArrayList<>();

        Doctor doc1 = new Doctor("DR01","Dr. Anil","Cardiology",1200);
        Doctor doc2 = new Doctor("DR02","Dr. Meera","General Medicine",600);
        doc1.addSlot("2025-09-01 10:00");
        doc1.addSlot("2025-09-01 11:00");
        doc2.addSlot("2025-09-01 10:30");

        doctors.add(doc1); doctors.add(doc2);

        Patient p1 = new Patient("P001","Rahul",35,"M","9876500001");
        Patient p2 = new Patient("P002","Priya",28,"F","9876500002");
        patients.add(p1); patients.add(p2);

        boolean booked1 = doc1.bookSlot("2025-09-01 10:00");
        if (booked1) {
            Appointment a1 = new Appointment("A001", p1, doc1, "2025-09-01", "10:00");
            appointments.add(a1);
            doc1.patientsHandled++;
            System.out.println("Appointment scheduled: " + a1);
        }

        boolean booked2 = doc2.bookSlot("2025-09-01 10:30");
        if (booked2) {
            Appointment a2 = new Appointment("A002", p2, doc2, "2025-09-01", "10:30");
            appointments.add(a2);
            doc2.patientsHandled++;
            System.out.println("Appointment scheduled: " + a2);
        }

        System.out.println();
        System.out.println("Billing:");
        for (Appointment a : appointments) {
            System.out.println(a.appointmentId + " bill: Rs." + a.generateBill());
        }

        System.out.println();
        System.out.println("Cancelling A001...");
        for (Appointment a : appointments) {
            if (a.appointmentId.equals("A001")) { a.cancel(); System.out.println("Cancelled: " + a.appointmentId); }
        }

        System.out.println();
        Appointment.generateHospitalReport(doctors, patients, appointments);

        System.out.println();
        System.out.println("Patient Records:");
        for (Patient p : patients) System.out.println(p);
    }
}
