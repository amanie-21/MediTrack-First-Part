
package com.meditrack.platform.service;

import com.meditrack.platform.domain.MedicalRecord;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class MedicalRecordManager {

    private final JdbcTemplate jdbcTemplate;
    private final PatientManager patientManager;
    private final DoctorManager doctorManager;

    public MedicalRecordManager(
            JdbcTemplate jdbcTemplate,
            PatientManager patientManager,
            DoctorManager doctorManager) {
        this.jdbcTemplate = jdbcTemplate;
        this.patientManager = patientManager;
        this.doctorManager = doctorManager;
    }

    private boolean isValidRecordId(String id) {
        return id != null && id.trim().matches("MR-\\d{4}-[A-Za-z]{2,}-\\d{3,}");
    }

    public synchronized String createRecord(MedicalRecord record) {
        if (record == null) return "Cannot create a null medical record.";

        if (!isValidRecordId(record.getRecordId())) {
            return "Invalid Record ID format. Expected MR-YYYY-DIAG-NNN (e.g., MR-2026-CAR-001).";
        }

        String recordId = record.getRecordId().trim().toUpperCase();
        String patientId = record.getPatientId().trim().toUpperCase();
        String doctorId = record.getDoctorId().trim().toUpperCase();

        if (searchRecord(recordId) != null) {
            return "Medical record ID " + recordId + " already exists.";
        }

        if (patientManager.searchPatient(patientId) == null) {
            return "Patient ID " + patientId + " is not registered.";
        }

        if (doctorManager.searchDoctor(doctorId) == null) {
            return "Doctor ID " + doctorId + " is not registered.";
        }

        record.setRecordId(recordId);
        record.setPatientId(patientId);
        record.setDoctorId(doctorId);

        jdbcTemplate.update(
            "INSERT INTO medical_records (record_id, patient_id, doctor_id, diagnosis, treatment, record_date) VALUES (?, ?, ?, ?, ?, ?)",
            record.getRecordId(),
            record.getPatientId(),
            record.getDoctorId(),
            record.getDiagnosis(),
            record.getTreatment(),
            record.getDate()
        );

        return null;
    }

    public synchronized MedicalRecord searchRecord(String recordId) {
        if (recordId == null) return null;

        List<MedicalRecord> results = jdbcTemplate.query(
            "SELECT * FROM medical_records WHERE UPPER(record_id) = UPPER(?)",
            (rs, rowNum) -> new MedicalRecord(
                rs.getString("record_id"),
                rs.getString("patient_id"),
                rs.getString("doctor_id"),
                rs.getString("diagnosis"),
                rs.getString("treatment"),
                rs.getString("record_date")
            ),
            recordId.trim()
        );

        return results.isEmpty() ? null : results.get(0);
    }

    public synchronized List<MedicalRecord> getAllRecords() {
        return jdbcTemplate.query(
            "SELECT * FROM medical_records ORDER BY record_date DESC, record_id",
            (rs, rowNum) -> new MedicalRecord(
                rs.getString("record_id"),
                rs.getString("patient_id"),
                rs.getString("doctor_id"),
                rs.getString("diagnosis"),
                rs.getString("treatment"),
                rs.getString("record_date")
            )
        );
    }
}
