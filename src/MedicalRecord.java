public class MedicalRecord {
    private String recordId;
    private String patientId;
    private String doctorId;
    private String diagnosis;
    private String treatment;
    private String date;

    public MedicalRecord(String recordId, String patientId, String doctorId, String diagnosis, String treatment, String date) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.date = date;
    }

    public String getRecordId() { return recordId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getDiagnosis() { return diagnosis; }
    public String getTreatment() { return treatment; }
    public String getDate() { return date; }

    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
    public void setDate(String date) { this.date = date; }

    public void displayRecordInfo() {
        System.out.println("Record ID: " + recordId + " | Date: " + date + " | Patient ID: " + patientId + " | Doctor ID: " + doctorId + " | Diagnosis: " + diagnosis + " | Treatment: " + treatment);
    }
}
