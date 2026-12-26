
package com.meditrack.platform.service;

import com.meditrack.platform.domain.Appointment;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class AppointmentManager {

    private final JdbcTemplate jdbcTemplate;
    private final PatientManager patientManager;
    private final DoctorManager doctorManager;

    public AppointmentManager(
            JdbcTemplate jdbcTemplate,
            PatientManager patientManager,
            DoctorManager doctorManager) {
        this.jdbcTemplate = jdbcTemplate;
        this.patientManager = patientManager;
        this.doctorManager = doctorManager;
    }

    private boolean isValidAppointmentId(String id) {
        return id != null && id.trim().matches("APP-\\d{4}-\\d{3,}");
    }

    public synchronized boolean checkAvailability(String doctorId, String date, String time) {
        if (doctorId == null || date == null || time == null) return false;

        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM appointments " +
            "WHERE UPPER(doctor_id) = UPPER(?) " +
            "AND appointment_date = ? " +
            "AND appointment_time = ? " +
            "AND UPPER(status) <> 'CANCELLED'",
            Integer.class,
            doctorId.trim(),
            date.trim(),
            time.trim()
        );

        return count != null && count == 0;
    }

    public synchronized String bookAppointment(Appointment appointment) {
        if (appointment == null) return "Cannot book a null appointment.";

        if (!isValidAppointmentId(appointment.getAppointmentId())) {
            return "Invalid Appointment ID format. Expected APP-YYYY-NNN (e.g., APP-2026-001).";
        }

        String appointmentId = appointment.getAppointmentId().trim().toUpperCase();
        String patientId = appointment.getPatientId().trim().toUpperCase();
        String doctorId = appointment.getDoctorId().trim().toUpperCase();

        if (searchAppointment(appointmentId) != null) {
            return "Appointment ID " + appointmentId + " already exists.";
        }

        if (patientManager.searchPatient(patientId) == null) {
            return "Patient ID " + patientId + " is not registered.";
        }

        if (doctorManager.searchDoctor(doctorId) == null) {
            return "Doctor ID " + doctorId + " is not registered.";
        }

        if (!checkAvailability(doctorId, appointment.getDate(), appointment.getTime())) {
            return "Doctor " + doctorId + " already has a scheduled appointment on "
                + appointment.getDate() + " at " + appointment.getTime() + ".";
        }

        appointment.setAppointmentId(appointmentId);
        appointment.setPatientId(patientId);
        appointment.setDoctorId(doctorId);
        appointment.setStatus("Scheduled");

        jdbcTemplate.update(
            "INSERT INTO appointments " +
            "(appointment_id, patient_id, doctor_id, appointment_date, appointment_time, status) " +
            "VALUES (?, ?, ?, ?, ?, ?)",
            appointment.getAppointmentId(),
            appointment.getPatientId(),
            appointment.getDoctorId(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getStatus()
        );

        return null;
    }

    public synchronized Appointment searchAppointment(String appointmentId) {
        if (appointmentId == null) return null;

        List<Appointment> results = jdbcTemplate.query(
            "SELECT * FROM appointments WHERE UPPER(appointment_id) = UPPER(?)",
            (rs, rowNum) -> new Appointment(
                rs.getString("appointment_id"),
                rs.getString("patient_id"),
                rs.getString("doctor_id"),
                rs.getString("appointment_date"),
                rs.getString("appointment_time"),
                rs.getString("status")
            ),
            appointmentId.trim()
        );

        return results.isEmpty() ? null : results.get(0);
    }

    public synchronized String cancelAppointment(String appointmentId) {
        Appointment existing = searchAppointment(appointmentId);

        if (existing == null) {
            return "Appointment " + appointmentId + " not found.";
        }

        jdbcTemplate.update(
            "UPDATE appointments SET status = 'Cancelled' WHERE UPPER(appointment_id) = UPPER(?)",
            appointmentId.trim()
        );

        return null;
    }

    public synchronized List<Appointment> getScheduledQueue() {
        return jdbcTemplate.query(
            "SELECT * FROM appointments ORDER BY appointment_date, appointment_time",
            (rs, rowNum) -> new Appointment(
                rs.getString("appointment_id"),
                rs.getString("patient_id"),
                rs.getString("doctor_id"),
                rs.getString("appointment_date"),
                rs.getString("appointment_time"),
                rs.getString("status")
            )
        );
    }
}
