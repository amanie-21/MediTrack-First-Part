import java.util.ArrayList;

public class AppointmentManager {
    private ArrayList<Appointment> appointments;
    private PatientManager patientManager;
    private DoctorManager doctorManager;

    public AppointmentManager(PatientManager patientManager, DoctorManager doctorManager) {
        this.appointments = new ArrayList<>();
        this.patientManager = patientManager;
        this.doctorManager = doctorManager;
    }

    private boolean isValidAppointmentId(String id) {
        return id != null && id.matches("APP-\\d{4}-\\d{3,}");
    }

    public boolean checkAvailability(String doctorId, String date, String time) {
        if (doctorId == null || date == null || time == null) return false;
        for (Appointment a : appointments) {
            boolean sameDoctor = a.getDoctorId().equalsIgnoreCase(doctorId);
            boolean sameDate = a.getDate().equalsIgnoreCase(date);
            boolean sameTime = a.getTime().equalsIgnoreCase(time);
            boolean isActive = !"Cancelled".equalsIgnoreCase(a.getStatus());
            if (sameDoctor && sameDate && sameTime && isActive) {
                return false;
            }
        }
        return true;
    }

    public void bookAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("Error: Cannot book a null appointment.");
            return;
        }
        if (!isValidAppointmentId(appointment.getAppointmentId())) {
            System.out.println("Error: Invalid Appointment ID format. Expected APP-YYYY-NNN (e.g., APP-2026-001).");
            return;
        }
        if (searchAppointment(appointment.getAppointmentId()) != null) {
            System.out.println("Error: Appointment ID " + appointment.getAppointmentId() + " already exists.");
            return;
        }
        if (patientManager == null || patientManager.searchPatient(appointment.getPatientId()) == null) {
            System.out.println("Error: Patient ID " + appointment.getPatientId() + " is not registered.");
            return;
        }
        if (doctorManager == null || doctorManager.searchDoctor(appointment.getDoctorId()) == null) {
            System.out.println("Error: Doctor ID " + appointment.getDoctorId() + " is not registered.");
            return;
        }
        if (!checkAvailability(appointment.getDoctorId(), appointment.getDate(), appointment.getTime())) {
            System.out.println("Error: Doctor " + appointment.getDoctorId() + " already has a scheduled appointment on " + appointment.getDate() + " at " + appointment.getTime() + ".");
            return;
        }
        appointment.setStatus("Scheduled");
        appointments.add(appointment);
        System.out.println("Appointment booked successfully: " + appointment.getAppointmentId() + " (Scheduled)");
    }

    public Appointment searchAppointment(String appointmentId) {
        if (appointmentId == null) return null;
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equalsIgnoreCase(appointmentId)) return a;
        }
        return null;
    }

    public void cancelAppointment(String appointmentId) {
        Appointment existing = searchAppointment(appointmentId);
        if (existing == null) {
            System.out.println("Error: Appointment ID " + appointmentId + " not found.");
            return;
        }
        existing.setStatus("Cancelled");
        System.out.println("Appointment " + appointmentId + " status updated to Cancelled.");
    }

    public void displayAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        System.out.println("\n--- All Appointments ---");
        for (Appointment a : appointments) {
            a.displayAppointmentInfo();
        }
    }

    public void displayScheduledQueue() {
        ArrayList<Appointment> scheduled = new ArrayList<>();
        for (Appointment a : appointments) {
            if ("Scheduled".equalsIgnoreCase(a.getStatus())) {
                scheduled.add(a);
            }
        }
        for (int i = 0; i < scheduled.size() - 1; i++) {
            for (int j = 0; j < scheduled.size() - i - 1; j++) {
                String slotA = scheduled.get(j).getDate() + " " + scheduled.get(j).getTime();
                String slotB = scheduled.get(j + 1).getDate() + " " + scheduled.get(j + 1).getTime();
                if (slotA.compareToIgnoreCase(slotB) > 0) {
                    Appointment temp = scheduled.get(j);
                    scheduled.set(j, scheduled.get(j + 1));
                    scheduled.set(j + 1, temp);
                }
            }
        }
        System.out.println("\n--- Ordered Scheduled Appointment Queue ---");
        if (scheduled.isEmpty()) {
            System.out.println("No scheduled appointments in queue.");
            return;
        }
        for (Appointment a : scheduled) {
            a.displayAppointmentInfo();
        }
    }
}
