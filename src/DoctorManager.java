import java.util.ArrayList;

public class DoctorManager {
    private ArrayList<Doctor> doctors;

    public DoctorManager() {
        this.doctors = new ArrayList<>();
    }

    private boolean isValidDoctorId(String id) {
        return id != null && id.matches("DOC-\\d{3,}");
    }

    public void registerDoctor(Doctor doctor) {
        if (doctor == null) {
            System.out.println("Error: Cannot register a null doctor.");
            return;
        }
        if (!isValidDoctorId(doctor.getDoctorId())) {
            System.out.println("Error: Invalid Doctor ID format. Expected DOC-NNN (e.g., DOC-001).");
            return;
        }
        if (searchDoctor(doctor.getDoctorId()) != null) {
            System.out.println("Error: Doctor ID " + doctor.getDoctorId() + " already exists.");
            return;
        }
        doctors.add(doctor);
        System.out.println("Doctor registered successfully: " + doctor.getDoctorId());
    }

    public Doctor searchDoctor(String doctorId) {
        if (doctorId == null) return null;
        for (Doctor d : doctors) {
            if (d.getDoctorId().equalsIgnoreCase(doctorId)) return d;
        }
        return null;
    }

    public void updateDoctor(String doctorId, Doctor updatedDoctor) {
        if (updatedDoctor == null) {
            System.out.println("Error: Updated doctor data is missing.");
            return;
        }
        Doctor existing = searchDoctor(doctorId);
        if (existing == null) {
            System.out.println("Error: Doctor with ID " + doctorId + " not found.");
            return;
        }
        existing.setFullName(updatedDoctor.getFullName());
        existing.setSpecialization(updatedDoctor.getSpecialization());
        existing.setPhoneNumber(updatedDoctor.getPhoneNumber());
        System.out.println("Doctor record updated for ID: " + doctorId);
    }

    public void displayDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No registered doctors found.");
            return;
        }
        System.out.println("\n--- Registered Doctors ---");
        for (Doctor d : doctors) {
            d.displayDoctorInfo();
        }
    }
}
