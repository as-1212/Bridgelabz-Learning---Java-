import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

final class MedicalRecord {
    private final String recordId;
    private final String patientDNA;
    private final String[] allergies;
    private final String[] medicalHistory;
    private final LocalDate birthDate;
    private final String bloodType;

    public MedicalRecord(String recordId, String patientDNA, String[] allergies, String[] medicalHistory, LocalDate birthDate, String bloodType) {
        if (recordId == null || recordId.isEmpty()) throw new IllegalArgumentException("recordId");
        if (patientDNA == null || patientDNA.isEmpty()) throw new IllegalArgumentException("patientDNA");
        if (birthDate == null) throw new IllegalArgumentException("birthDate");
        if (bloodType == null || bloodType.isEmpty()) throw new IllegalArgumentException("bloodType");
        this.recordId = recordId;
        this.patientDNA = patientDNA;
        this.allergies = allergies == null ? new String[0] : Arrays.copyOf(allergies, allergies.length);
        this.medicalHistory = medicalHistory == null ? new String[0] : Arrays.copyOf(medicalHistory, medicalHistory.length);
        this.birthDate = birthDate;
        this.bloodType = bloodType;
    }

    public String getRecordId() { return recordId; }
    public String getPatientDNA() { return patientDNA; }
    public String[] getAllergies() { return Arrays.copyOf(allergies, allergies.length); }
    public String[] getMedicalHistory() { return Arrays.copyOf(medicalHistory, medicalHistory.length); }
    public LocalDate getBirthDate() { return birthDate; }
    public String getBloodType() { return bloodType; }

    public final boolean isAllergicTo(String substance) {
        if (substance == null) return false;
        for (String a : allergies) if (substance.equalsIgnoreCase(a)) return true;
        return false;
    }

    @Override
    public String toString() {
        return "MedicalRecord[" + recordId + ", blood=" + bloodType + ", birth=" + birthDate + "]";
    }
}

class Patient {
    private final String patientId;
    private final MedicalRecord medicalRecord;
    private String currentName;
    private String emergencyContact;
    private String insuranceInfo;
    private int roomNumber;
    private String attendingPhysician;

    static final String HOSPITAL_POLICY = "HIPAA_STRICT";

    Patient(String name, MedicalRecord record) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("name");
        if (record == null) throw new IllegalArgumentException("medicalRecord");
        this.patientId = "P-" + UUID.randomUUID().toString();
        this.currentName = name;
        this.medicalRecord = record;
        this.emergencyContact = "";
        this.insuranceInfo = "";
        this.roomNumber = -1;
        this.attendingPhysician = "";
    }

    Patient(String name, String emergencyContact, String insuranceInfo) {
        this(name, new MedicalRecord("MR-" + UUID.randomUUID().toString(), "DNA:temp", new String[0], new String[0], LocalDate.now().minusYears(30), "O+"));
        this.emergencyContact = emergencyContact;
        this.insuranceInfo = insuranceInfo;
    }

    Patient(MedicalRecord record) {
        this("Unnamed", record);
    }

    public String getPatientId() { return patientId; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
    public String getCurrentName() { return currentName; }
    public void setCurrentName(String currentName) { this.currentName = currentName; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    public String getInsuranceInfo() { return insuranceInfo; }
    public void setInsuranceInfo(String insuranceInfo) { this.insuranceInfo = insuranceInfo; }
    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { if (roomNumber < 0) throw new IllegalArgumentException("room"); this.roomNumber = roomNumber; }
    public String getAttendingPhysician() { return attendingPhysician; }
    public void setAttendingPhysician(String attendingPhysician) { this.attendingPhysician = attendingPhysician; }

    String getBasicInfo() {
        return "ID:" + patientId + ";Name:" + currentName + ";Room:" + roomNumber;
    }

    public String getPublicInfo() {
        return "Name:" + currentName + ";Room:" + (roomNumber >= 0 ? roomNumber : -1);
    }

    @Override
    public String toString() {
        return "Patient[" + patientId + ", name=" + currentName + ", room=" + roomNumber + "]";
    }
}

final class Doctor {
    private final String licenseNumber;
    private final String specialty;
    private final Set<String> certifications;

    public Doctor(String licenseNumber, String specialty, Set<String> certifications) {
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("license");
        if (specialty == null) specialty = "";
        this.licenseNumber = licenseNumber;
        this.specialty = specialty;
        this.certifications = certifications == null ? Collections.emptySet() : Collections.unmodifiableSet(new HashSet<>(certifications));
    }

    public String getLicenseNumber() { return licenseNumber; }
    public String getSpecialty() { return specialty; }
    public Set<String> getCertifications() { return certifications; }

    public boolean canAccessSensitive() { return true; }
}

final class Nurse {
    private final String nurseId;
    private final String shift;
    private final List<String> qualifications;

    public Nurse(String nurseId, String shift, List<String> qualifications) {
        this.nurseId = nurseId;
        this.shift = shift == null ? "" : shift;
        this.qualifications = qualifications == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<>(qualifications));
    }

    public String getNurseId() { return nurseId; }
    public String getShift() { return shift; }
    public List<String> getQualifications() { return qualifications; }

    public boolean canAccessSensitive() { return false; }
}

final class Administrator {
    private final String adminId;
    private final List<String> accessPermissions;

    public Administrator(String adminId, List<String> accessPermissions) {
        this.adminId = adminId;
        this.accessPermissions = accessPermissions == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<>(accessPermissions));
    }

    public String getAdminId() { return adminId; }
    public List<String> getAccessPermissions() { return accessPermissions; }

    public boolean canAccessSensitive() { return accessPermissions.contains("MEDICAL_READ"); }
}

class HospitalSystem {
    private final Map<String, Object> patientRegistry = new HashMap<>();
    public static final String SYSTEM_VERSION = "1.0-HOSP";

    public boolean admitPatient(Object patient, Object staff) {
        if (!(patient instanceof Patient)) return false;
        if (!validateStaffAccess(staff, patient)) return false;
        Patient p = (Patient) patient;
        patientRegistry.put(p.getPatientId(), p);
        return true;
    }

    private boolean validateStaffAccess(Object staff, Object patient) {
        if (staff instanceof Doctor) return true;
        if (staff instanceof Administrator) return ((Administrator) staff).canAccessSensitive();
        if (staff instanceof Nurse) return true;
        return false;
    }

    boolean dischargePatient(String patientId, Object staff) {
        if (staff instanceof Doctor || staff instanceof Administrator) {
            return patientRegistry.remove(patientId) != null;
        }
        return false;
    }

    List<Patient> listPatientsForStaff(Object staff) {
        List<Patient> result = new ArrayList<>();
        for (Object o : patientRegistry.values()) {
            if (o instanceof Patient) result.add((Patient) o);
        }
        return result;
    }

    static String auditTrail(Object actor, String action) {
        return LocalDate.now().format(DateTimeFormatter.ISO_DATE) + " | " + actor.getClass().getSimpleName() + " | " + action;
    }

    public static void main(String[] args) {
        MedicalRecord mr = new MedicalRecord("MR-1001", "DNA-XYZ", new String[]{"Peanut"}, new String[]{"Appendectomy"}, LocalDate.of(1990,1,1), "A+");
        Patient p = new Patient("Alice", mr);
        p.setRoomNumber(204);
        p.setAttendingPhysician("Dr. Strange");
        Doctor dr = new Doctor("LIC-12345", "Cardiology", new HashSet<>(Arrays.asList("ACLS")));
        Nurse nr = new Nurse("N-01", "Night", Arrays.asList("RN"));
        Administrator adm = new Administrator("ADM-1", Arrays.asList("MEDICAL_READ","ADMIN"));

        HospitalSystem hs = new HospitalSystem();
        System.out.println("Admit by Doctor: " + hs.admitPatient(p, dr));
        System.out.println("Admit by Nurse: " + hs.admitPatient(new Patient("Bob", "999-111", "Ins-1"), nr));
        System.out.println("Patient public info: " + p.getPublicInfo());
        System.out.println("Patient basic info (staff): " + p.getBasicInfo());
        System.out.println("Audit: " + HospitalSystem.auditTrail(dr, "Admitted patient " + p.getPatientId()));
        System.out.println("Admin discharge Bob allowed: " + hs.dischargePatient("nonexistent", adm));
    }
}
