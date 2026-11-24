import java.util.ArrayList;

public class MedicalRecordManager {
    private ArrayList<MedicalRecord> records;
    private PatientManager patientManager;
    private DoctorManager doctorManager;

    public MedicalRecordManager(PatientManager patientManager, DoctorManager doctorManager) {
        this.records = new ArrayList<>();
        this.patientManager = patientManager;
        this.doctorManager = doctorManager;
    }

    private boolean isValidRecordId(String id) {
        return id != null && id.matches("MR-\\d{4}-[A-Za-z]{2,}-\\d{3,}");
    }

    public void createRecord(MedicalRecord record) {
        if (record == null) {
            System.out.println("Error: Cannot create a null medical record.");
            return;
        }
        if (!isValidRecordId(record.getRecordId())) {
            System.out.println("Error: Invalid Record ID format. Expected MR-YYYY-DIAG-NNN (e.g., MR-2026-CAR-001).");
            return;
        }
        if (searchRecord(record.getRecordId()) != null) {
            System.out.println("Error: Medical record ID " + record.getRecordId() + " already exists.");
            return;
        }
        if (patientManager == null || patientManager.searchPatient(record.getPatientId()) == null) {
            System.out.println("Error: Patient ID " + record.getPatientId() + " is not registered.");
            return;
        }
        if (doctorManager == null || doctorManager.searchDoctor(record.getDoctorId()) == null) {
            System.out.println("Error: Doctor ID " + record.getDoctorId() + " is not registered.");
            return;
        }
        records.add(record);
        System.out.println("Medical record created successfully: " + record.getRecordId());
    }

    public MedicalRecord searchRecord(String recordId) {
        if (recordId == null) return null;
        for (MedicalRecord r : records) {
            if (r.getRecordId().equalsIgnoreCase(recordId)) return r;
        }
        return null;
    }

    public void displayPatientRecords(String patientId) {
        boolean foundAny = false;
        System.out.println("\n--- Medical Records for Patient " + patientId + " ---");
        for (MedicalRecord r : records) {
            if (r.getPatientId().equalsIgnoreCase(patientId)) {
                r.displayRecordInfo();
                foundAny = true;
            }
        }
        if (!foundAny) {
            System.out.println("No medical records found for patient ID: " + patientId);
        }
    }
}
