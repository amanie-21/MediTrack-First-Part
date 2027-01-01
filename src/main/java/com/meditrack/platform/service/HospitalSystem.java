
package com.meditrack.platform.service;

import com.meditrack.platform.domain.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class HospitalSystem {

    private final PatientManager patientManager;
    private final DoctorManager doctorManager;
    private final MedicalRecordManager medicalRecordManager;
    private final AppointmentManager appointmentManager;

    public HospitalSystem(JdbcTemplate jdbcTemplate) {

        patientManager = new PatientManager(jdbcTemplate);
        doctorManager = new DoctorManager(jdbcTemplate);

        medicalRecordManager = new MedicalRecordManager(
            jdbcTemplate, patientManager, doctorManager
        );

        appointmentManager = new AppointmentManager(
            jdbcTemplate, patientManager, doctorManager
        );

        initializeSampleData();
    }

    private void initializeSampleData() {

        if (patientManager.getAllPatients().isEmpty()) {
            patientManager.registerPatient(
                new Patient(
                    "TG-2026-001",
                    "Abebe Bikila",
                    34,
                    "Male",
                    "+251-911-000111"
                )
            );
        }

        if (doctorManager.getAllDoctors().isEmpty()) {
            doctorManager.registerDoctor(
                new Doctor(
                    "DOC-001",
                    "Dr. Hanna Tadesse",
                    "Cardiology",
                    "+251-911-222333"
                )
            );
        }

        if (medicalRecordManager.getAllRecords().isEmpty()) {
            medicalRecordManager.createRecord(
                new MedicalRecord(
                    "MR-2026-CAR-001",
                    "TG-2026-001",
                    "DOC-001",
                    "Routine checkup",
                    "Continue exercise",
                    "2026-12-25"
                )
            );
        }

        if (appointmentManager.getScheduledQueue().isEmpty()) {
            appointmentManager.bookAppointment(
                new Appointment(
                    "APP-2026-001",
                    "TG-2026-001",
                    "DOC-001",
                    "2026-12-26",
                    "09:30",
                    "Scheduled"
                )
            );
        }
    }

    public PatientManager getPatientManager() {
        return patientManager;
    }

    public DoctorManager getDoctorManager() {
        return doctorManager;
    }

    public MedicalRecordManager getMedicalRecordManager() {
        return medicalRecordManager;
    }

    public AppointmentManager getAppointmentManager() {
        return appointmentManager;
    }
}
