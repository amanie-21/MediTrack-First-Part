import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HospitalSystem system = new HospitalSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("===================================================");
        System.out.println("  MediTrack - Patient Record & Appointment System");
        System.out.println("===================================================");

        while (running) {
            printMainMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handlePatientMenu(scanner, system.getPatientManager());
                    break;
                case "2":
                    handleDoctorMenu(scanner, system.getDoctorManager());
                    break;
                case "3":
                    handleMedicalRecordMenu(scanner, system.getMedicalRecordManager());
                    break;
                case "4":
                    handleAppointmentMenu(scanner, system.getAppointmentManager());
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting MediTrack. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number from 0 to 4.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Patient Management");
        System.out.println("2. Doctor Management");
        System.out.println("3. Medical Records Management");
        System.out.println("4. Appointment Management");
        System.out.println("0. Exit");
    }

    private static int readIntInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static void handlePatientMenu(Scanner scanner, PatientManager patientManager) {
        System.out.println("\n[Patient Management]");
        System.out.println("1. Register Patient (ID format: TG-YYYY-NNN)");
        System.out.println("2. Search Patient by ID");
        System.out.println("3. Update Patient");
        System.out.println("4. Display All Patients");
        System.out.print("Choose an action: ");
        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                System.out.print("Patient ID (e.g., TG-2026-001): ");
                String id = scanner.nextLine().trim();
                System.out.print("Full Name: ");
                String name = scanner.nextLine().trim();
                int age = readIntInput(scanner, "Age: ");
                System.out.print("Gender: ");
                String gender = scanner.nextLine().trim();
                System.out.print("Phone Number: ");
                String phone = scanner.nextLine().trim();
                patientManager.registerPatient(new Patient(id, name, age, gender, phone));
                break;
            case "2":
                System.out.print("Enter Patient ID to search: ");
                Patient found = patientManager.searchPatient(scanner.nextLine().trim());
                if (found != null) found.displayPatientInfo();
                else System.out.println("Patient not found.");
                break;
            case "3":
                System.out.print("Enter Patient ID to update: ");
                String updateId = scanner.nextLine().trim();
                System.out.print("New Full Name: ");
                String newName = scanner.nextLine().trim();
                int newAge = readIntInput(scanner, "New Age: ");
                System.out.print("New Gender: ");
                String newGender = scanner.nextLine().trim();
                System.out.print("New Phone Number: ");
                String newPhone = scanner.nextLine().trim();
                patientManager.updatePatient(updateId, new Patient(updateId, newName, newAge, newGender, newPhone));
                break;
            case "4":
                patientManager.displayPatients();
                break;
            default:
                System.out.println("Returning to main menu.");
        }
    }

    private static void handleDoctorMenu(Scanner scanner, DoctorManager doctorManager) {
        System.out.println("\n[Doctor Management]");
        System.out.println("1. Register Doctor (ID format: DOC-NNN)");
        System.out.println("2. Search Doctor by ID");
        System.out.println("3. Update Doctor");
        System.out.println("4. Display All Doctors");
        System.out.print("Choose an action: ");
        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                System.out.print("Doctor ID (e.g., DOC-001): ");
                String id = scanner.nextLine().trim();
                System.out.print("Full Name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Specialization: ");
                String spec = scanner.nextLine().trim();
                System.out.print("Phone Number: ");
                String phone = scanner.nextLine().trim();
                doctorManager.registerDoctor(new Doctor(id, name, spec, phone));
                break;
            case "2":
                System.out.print("Enter Doctor ID to search: ");
                Doctor found = doctorManager.searchDoctor(scanner.nextLine().trim());
                if (found != null) found.displayDoctorInfo();
                else System.out.println("Doctor not found.");
                break;
            case "3":
                System.out.print("Enter Doctor ID to update: ");
                String updateId = scanner.nextLine().trim();
                System.out.print("New Full Name: ");
                String newName = scanner.nextLine().trim();
                System.out.print("New Specialization: ");
                String newSpec = scanner.nextLine().trim();
                System.out.print("New Phone Number: ");
                String newPhone = scanner.nextLine().trim();
                doctorManager.updateDoctor(updateId, new Doctor(updateId, newName, newSpec, newPhone));
                break;
            case "4":
                doctorManager.displayDoctors();
                break;
            default:
                System.out.println("Returning to main menu.");
        }
    }

    private static void handleMedicalRecordMenu(Scanner scanner, MedicalRecordManager recordManager) {
        System.out.println("\n[Medical Records Management]");
        System.out.println("1. Create Medical Record (ID format: MR-YYYY-DIAG-NNN)");
        System.out.println("2. Search Medical Record by ID");
        System.out.println("3. Display Records for a Patient");
        System.out.print("Choose an action: ");
        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                System.out.print("Record ID (e.g., MR-2026-CAR-001): ");
                String recordId = scanner.nextLine().trim();
                System.out.print("Patient ID: ");
                String patientId = scanner.nextLine().trim();
                System.out.print("Doctor ID: ");
                String doctorId = scanner.nextLine().trim();
                System.out.print("Diagnosis: ");
                String diagnosis = scanner.nextLine().trim();
                System.out.print("Treatment: ");
                String treatment = scanner.nextLine().trim();
                System.out.print("Date (YYYY-MM-DD): ");
                String date = scanner.nextLine().trim();
                recordManager.createRecord(new MedicalRecord(recordId, patientId, doctorId, diagnosis, treatment, date));
                break;
            case "2":
                System.out.print("Enter Record ID to search: ");
                MedicalRecord found = recordManager.searchRecord(scanner.nextLine().trim());
                if (found != null) found.displayRecordInfo();
                else System.out.println("Medical record not found.");
                break;
            case "3":
                System.out.print("Enter Patient ID: ");
                recordManager.displayPatientRecords(scanner.nextLine().trim());
                break;
            default:
                System.out.println("Returning to main menu.");
        }
    }

    private static void handleAppointmentMenu(Scanner scanner, AppointmentManager appointmentManager) {
        System.out.println("\n[Appointment Management]");
        System.out.println("1. Book Appointment (ID format: APP-YYYY-NNN)");
        System.out.println("2. Search Appointment by ID");
        System.out.println("3. Cancel Appointment");
        System.out.println("4. Display All Appointments");
        System.out.println("5. Check Doctor Availability");
        System.out.println("6. View Ordered Scheduled Queue");
        System.out.print("Choose an action: ");
        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                System.out.print("Appointment ID (e.g., APP-2026-001): ");
                String appId = scanner.nextLine().trim();
                System.out.print("Patient ID: ");
                String patientId = scanner.nextLine().trim();
                System.out.print("Doctor ID: ");
                String doctorId = scanner.nextLine().trim();
                System.out.print("Date (YYYY-MM-DD): ");
                String date = scanner.nextLine().trim();
                System.out.print("Time (e.g., 09:30): ");
                String time = scanner.nextLine().trim();
                appointmentManager.bookAppointment(new Appointment(appId, patientId, doctorId, date, time, "Scheduled"));
                break;
            case "2":
                System.out.print("Enter Appointment ID to search: ");
                Appointment found = appointmentManager.searchAppointment(scanner.nextLine().trim());
                if (found != null) found.displayAppointmentInfo();
                else System.out.println("Appointment not found.");
                break;
            case "3":
                System.out.print("Enter Appointment ID to cancel: ");
                appointmentManager.cancelAppointment(scanner.nextLine().trim());
                break;
            case "4":
                appointmentManager.displayAppointments();
                break;
            case "5":
                System.out.print("Doctor ID: ");
                String docId = scanner.nextLine().trim();
                System.out.print("Date (YYYY-MM-DD): ");
                String checkDate = scanner.nextLine().trim();
                System.out.print("Time: ");
                String checkTime = scanner.nextLine().trim();
                boolean available = appointmentManager.checkAvailability(docId, checkDate, checkTime);
                System.out.println(available ? "Doctor is available." : "Doctor is NOT available at that time.");
                break;
            case "6":
                appointmentManager.displayScheduledQueue();
                break;
            default:
                System.out.println("Returning to main menu.");
        }
    }
}
