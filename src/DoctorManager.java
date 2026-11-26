
import java.util.ArrayList;
import java.util.List;

public class DoctorManager {
    private ArrayList<Doctor> doctors;

    public DoctorManager() {
        this.doctors = new ArrayList<>();
    }

    private boolean isValidDoctorId(String id) {
        return id != null && id.matches("DOC-\\d{3,}");
    }

    // 1. Register a doctor
    public boolean addDoctor(Doctor doctor) {
        if (doctor == null || !isValidDoctorId(doctor.getDoctorId())
                || searchDoctor(doctor.getDoctorId()) != null) {
            return false;
        }

        doctors.add(doctor);
        return true;
    }

    // 2. Search by doctor ID
    public Doctor searchDoctor(String doctorId) {
        if (doctorId == null) return null;

        for (Doctor doctor : doctors) {
            if (doctor.getDoctorId().equalsIgnoreCase(doctorId.trim())) {
                return doctor;
            }
        }
        return null;
    }

    // 3. Display all doctors
    public void displayDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No registered doctors found.");
            return;
        }

        System.out.println("\n--- Registered Doctors ---");
        for (Doctor doctor : doctors) {
            doctor.displayDoctorInfo();
        }
    }

    // 4. Return all doctors
    public ArrayList<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }

    // 5. Search by specialization
    public ArrayList<Doctor> findDoctorsBySpecialization(String specialization) {
        ArrayList<Doctor> matchedDoctors = new ArrayList<>();

        if (specialization == null || specialization.trim().isEmpty()) {
            return matchedDoctors;
        }

        for (Doctor doctor : doctors) {
            if (doctor.getSpecialization() != null &&
                doctor.getSpecialization().toLowerCase()
                    .contains(specialization.trim().toLowerCase())) {
                matchedDoctors.add(doctor);
            }
        }

        return matchedDoctors;
    }

    // 6. Update doctor information
    public boolean updateDoctor(String doctorId, Doctor updatedDoctor) {
        Doctor existing = searchDoctor(doctorId);

        if (existing == null || updatedDoctor == null) {
            return false;
        }

        existing.setFullName(updatedDoctor.getFullName());
        existing.setSpecialization(updatedDoctor.getSpecialization());
        existing.setPhoneNumber(updatedDoctor.getPhoneNumber());

        return true;
    }

    // 7. Remove a doctor
    public boolean removeDoctor(String doctorId) {
        Doctor existing = searchDoctor(doctorId);

        if (existing == null) {
            return false;
        }

        doctors.remove(existing);
        return true;
    }

    // Compatibility with the existing Main.java
    public void registerDoctor(Doctor doctor) {
        if (addDoctor(doctor)) {
            System.out.println("Doctor registered successfully: "
                    + doctor.getDoctorId());
        } else {
            System.out.println("Error: Invalid doctor or duplicate Doctor ID.");
        }
    }
}
