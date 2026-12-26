
package com.meditrack.platform.service;

import com.meditrack.platform.domain.Patient;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class PatientManager {

    private final JdbcTemplate jdbcTemplate;

    public PatientManager(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private boolean isValidPatientId(String id) {
        return id != null && id.trim().matches("TG-\\d{4}-\\d{3,}");
    }

    public synchronized String registerPatient(Patient patient) {
        if (patient == null) return "Cannot register a null patient.";

        if (!isValidPatientId(patient.getPatientId())) {
            return "Invalid Patient ID format. Expected TG-YYYY-NNN (e.g., TG-2026-001).";
        }

        String id = patient.getPatientId().trim().toUpperCase();

        if (searchPatient(id) != null) {
            return "Patient ID " + id + " already exists.";
        }

        patient.setPatientId(id);

        jdbcTemplate.update(
            "INSERT INTO patients (patient_id, full_name, age, gender, phone_number) VALUES (?, ?, ?, ?, ?)",
            patient.getPatientId(),
            patient.getFullName(),
            patient.getAge(),
            patient.getGender(),
            patient.getPhoneNumber()
        );

        return null;
    }

    public synchronized Patient searchPatient(String patientId) {
        if (patientId == null) return null;

        List<Patient> results = jdbcTemplate.query(
            "SELECT * FROM patients WHERE UPPER(patient_id) = UPPER(?)",
            (rs, rowNum) -> new Patient(
                rs.getString("patient_id"),
                rs.getString("full_name"),
                rs.getInt("age"),
                rs.getString("gender"),
                rs.getString("phone_number")
            ),
            patientId.trim()
        );

        return results.isEmpty() ? null : results.get(0);
    }

    public synchronized String updatePatient(String patientId, Patient updated) {
        Patient existing = searchPatient(patientId);

        if (existing == null) {
            return "Patient with ID " + patientId + " not found.";
        }

        if (updated == null) {
            return "Updated patient data is missing.";
        }

        jdbcTemplate.update(
            "UPDATE patients SET full_name = ?, age = ?, gender = ?, phone_number = ? WHERE UPPER(patient_id) = UPPER(?)",
            updated.getFullName(),
            updated.getAge(),
            updated.getGender(),
            updated.getPhoneNumber(),
            patientId.trim()
        );

        return null;
    }

    public synchronized List<Patient> getAllPatients() {
        return jdbcTemplate.query(
            "SELECT * FROM patients ORDER BY patient_id",
            (rs, rowNum) -> new Patient(
                rs.getString("patient_id"),
                rs.getString("full_name"),
                rs.getInt("age"),
                rs.getString("gender"),
                rs.getString("phone_number")
            )
        );
    }
}
