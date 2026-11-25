import java.util.ArrayList;

public class PatientManager {
    private ArrayList<Patient> patients;

    public PatientManager() {
        this.patients = new ArrayList<>();
    }

    private boolean isValidPatientId(String id) {
        return id != null && id.matches("TG-\\d{4}-\\d{3,}");
    }

    public void registerPatient(Patient patient) {
        if (patient == null) {
            System.out.println("Error: Cannot register a null patient.");
            return;
        }
        if (!isValidPatientId(patient.getPatientId())) {
            System.out.println("Error: Invalid Patient ID format. Expected TG-YYYY-NNN (e.g., TG-2026-001).");
            return;
        }
        if (searchPatient(patient.getPatientId()) != null) {
            System.out.println("Error: Patient ID " + patient.getPatientId() + " already exists.");
            return;
        }
        patients.add(patient);
        System.out.println("Patient registered successfully: " + patient.getPatientId());
    }

    public Patient searchPatient(String patientId) {
        if (patientId == null) return null;
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) return p;
        }
        return null;
    }

    public void updatePatient(String patientId, Patient updatedPatient) {
        if (updatedPatient == null) {
            System.out.println("Error: Updated patient data is missing.");
            return;
        }
        Patient existing = searchPatient(patientId);
        if (existing == null) {
            System.out.println("Error: Patient with ID " + patientId + " not found.");
            return;
        }
        existing.setFullName(updatedPatient.getFullName());
        existing.setAge(updatedPatient.getAge());
        existing.setGender(updatedPatient.getGender());
        existing.setPhoneNumber(updatedPatient.getPhoneNumber());
        System.out.println("Patient record updated for ID: " + patientId);
    }

    public void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("No registered patients found.");
            return;
        }
        System.out.println("\n--- Registered Patients ---");
        for (Patient p : patients) {
            p.displayPatientInfo();
        }
    }
}
