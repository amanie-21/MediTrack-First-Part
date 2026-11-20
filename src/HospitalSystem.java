public class HospitalSystem {
    private PatientManager patientManager;
    private DoctorManager doctorManager;
    private MedicalRecordManager medicalRecordManager;
    private AppointmentManager appointmentManager;

    public HospitalSystem() {
        this.patientManager = new PatientManager();
        this.doctorManager = new DoctorManager();
        this.medicalRecordManager = new MedicalRecordManager(this.patientManager, this.doctorManager);
        this.appointmentManager = new AppointmentManager(this.patientManager, this.doctorManager);
    }

    public PatientManager getPatientManager() { return patientManager; }
    public DoctorManager getDoctorManager() { return doctorManager; }
    public MedicalRecordManager getMedicalRecordManager() { return medicalRecordManager; }
    public AppointmentManager getAppointmentManager() { return appointmentManager; }
}
