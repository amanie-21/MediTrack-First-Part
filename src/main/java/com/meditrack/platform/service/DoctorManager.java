
package com.meditrack.platform.service;

import com.meditrack.platform.domain.Doctor;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class DoctorManager {

    private final JdbcTemplate jdbcTemplate;

    public DoctorManager(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private boolean isValidDoctorId(String id) {
        return id != null && id.trim().matches("DOC-\\d{3,}");
    }

    public synchronized String registerDoctor(Doctor doctor) {
        if (doctor == null) return "Cannot register a null doctor.";

        if (!isValidDoctorId(doctor.getDoctorId())) {
            return "Invalid Doctor ID format. Expected DOC-NNN (e.g., DOC-001).";
        }

        String id = doctor.getDoctorId().trim().toUpperCase();

        if (searchDoctor(id) != null) {
            return "Doctor ID " + id + " already exists.";
        }

        doctor.setDoctorId(id);

        jdbcTemplate.update(
            "INSERT INTO doctors (doctor_id, full_name, specialization, phone_number) VALUES (?, ?, ?, ?)",
            doctor.getDoctorId(),
            doctor.getFullName(),
            doctor.getSpecialization(),
            doctor.getPhoneNumber()
        );

        return null;
    }

    public synchronized Doctor searchDoctor(String doctorId) {
        if (doctorId == null) return null;

        List<Doctor> results = jdbcTemplate.query(
            "SELECT * FROM doctors WHERE UPPER(doctor_id) = UPPER(?)",
            (rs, rowNum) -> new Doctor(
                rs.getString("doctor_id"),
                rs.getString("full_name"),
                rs.getString("specialization"),
                rs.getString("phone_number")
            ),
            doctorId.trim()
        );

        return results.isEmpty() ? null : results.get(0);
    }

    public synchronized String updateDoctor(String doctorId, Doctor updated) {
        Doctor existing = searchDoctor(doctorId);

        if (existing == null) {
            return "Doctor with ID " + doctorId + " not found.";
        }

        if (updated == null) {
            return "Updated doctor data is missing.";
        }

        jdbcTemplate.update(
            "UPDATE doctors SET full_name = ?, specialization = ?, phone_number = ? WHERE UPPER(doctor_id) = UPPER(?)",
            updated.getFullName(),
            updated.getSpecialization(),
            updated.getPhoneNumber(),
            doctorId.trim()
        );

        return null;
    }

    public synchronized List<Doctor> getAllDoctors() {
        return jdbcTemplate.query(
            "SELECT * FROM doctors ORDER BY doctor_id",
            (rs, rowNum) -> new Doctor(
                rs.getString("doctor_id"),
                rs.getString("full_name"),
                rs.getString("specialization"),
                rs.getString("phone_number")
            )
        );
    }
}
