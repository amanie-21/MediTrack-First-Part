# MediTrack Code Documentation

**Project:** MediTrack – Hospital Patient Record and Appointment Management System  
**Course:** CS2010 – Object-Oriented Programming (Java)  
**Institution:** SIT  
**Repository:** https://github.com/amanie-21/MediTrack-First-Part

## 1. Project overview

MediTrack is a Java console application for organizing basic hospital information. It provides menu-driven operations for patient registration and maintenance, doctor information, medical records, and appointment scheduling.

The application is designed around object-oriented programming. Entity classes represent the information being managed, manager classes contain the operations for each area, and `HospitalSystem` connects the managers. `Main` provides the text-based user interface.

## 2. Team members

1. Amanuel Tilahun Bisema
2. Abdulhak Kedir Omer
3. Yasin Woticha Nure
4. Greaterthan Abebe Sarmiso
5. Hachalu Taressa Bekele

## 3. Source-code structure

All Java source files are located in the `src/` directory and use the default Java package.

| File | Responsibility |
|---|---|
| `Main.java` | Starts the application, displays the main menu, reads user input, and routes requests to the appropriate manager. |
| `HospitalSystem.java` | Creates and holds the four manager objects and provides access to them. |
| `Patient.java` | Represents a patient using patient ID, full name, age, gender, and phone number. |
| `PatientManager.java` | Registers, searches, updates, and displays patients. |
| `Doctor.java` | Represents a doctor using doctor ID, full name, specialization, and phone number. |
| `DoctorManager.java` | Registers, searches, displays, updates, removes, and filters doctors by specialization. |
| `MedicalRecord.java` | Represents a medical record, including its ID, patient, doctor, diagnosis, treatment, and date. |
| `MedicalRecordManager.java` | Validates and creates medical records, searches by record ID, and displays records for a patient. |
| `Appointment.java` | Represents an appointment, including patient, doctor, date, time, and status. |
| `AppointmentManager.java` | Books, searches, cancels, displays, checks availability, and orders scheduled appointments. |

## 4. Class and method documentation

### Main
- `main(String[] args)`: Creates the system and scanner, runs the main menu loop, and exits when the user selects 0.
- `printMainMenu()`: Displays the four management areas and exit option.
- `readIntInput(Scanner, String)`: Repeats the prompt until a valid whole number is entered.
- `handlePatientMenu(...)`: Collects patient details and calls patient-management operations.
- `handleDoctorMenu(...)`: Collects doctor details and calls doctor-management operations.
- `handleMedicalRecordMenu(...)`: Collects record details and calls medical-record operations.
- `handleAppointmentMenu(...)`: Collects appointment details and calls appointment operations.

### HospitalSystem
The constructor creates one instance of each manager. The manager getter methods allow the user interface and other managers to use the shared in-memory collections.

### Patient and PatientManager
`Patient` stores patient data and provides getters, setters for editable fields, and `displayPatientInfo()`.

`PatientManager` uses an `ArrayList<Patient>`. Its operations include:
- `registerPatient(Patient)`: checks for null input, validates the ID format, prevents duplicate IDs, and stores the patient.
- `searchPatient(String)`: searches by patient ID.
- `updatePatient(String, Patient)`: updates the existing patient's editable details.
- `displayPatients()`: displays all registered patients.
- `isValidPatientId(String)`: checks the `TG-YYYY-NNN` pattern.

### Doctor and DoctorManager
`Doctor` stores doctor data and provides accessors, setters, and `displayDoctorInfo()`.

`DoctorManager` uses an `ArrayList<Doctor>`. It supports:
- `addDoctor(Doctor)` and `registerDoctor(Doctor)`: add a doctor after ID and duplicate checks.
- `searchDoctor(String)`: find a doctor by ID.
- `displayDoctors()` and `getAllDoctors()`: display or return the registered doctors.
- `findDoctorsBySpecialization(String)`: return doctors whose specialization contains the search text.
- `updateDoctor(String, Doctor)`: update a doctor's editable details.
- `removeDoctor(String)`: remove a doctor by ID.
- `isValidDoctorId(String)`: checks the `DOC-NNN` pattern.

### MedicalRecord and MedicalRecordManager
`MedicalRecord` stores the record ID, patient ID, doctor ID, diagnosis, treatment, and date. It provides getters, setters for diagnosis/treatment/date, and `displayRecordInfo()`.

`MedicalRecordManager` stores records in an `ArrayList<MedicalRecord>` and uses the patient and doctor managers to verify that referenced IDs exist.
- `createRecord(MedicalRecord)`: validates the record, prevents duplicate record IDs, checks the patient and doctor references, and stores it.
- `searchRecord(String)`: searches by record ID.
- `displayPatientRecords(String)`: displays all records associated with a patient ID.
- `isValidRecordId(String)`: checks the `MR-YYYY-DIAG-NNN` pattern.

### Appointment and AppointmentManager
`Appointment` stores appointment ID, patient ID, doctor ID, date, time, and status. It provides getters, setters for date/time/status, and `displayAppointmentInfo()`.

`AppointmentManager` stores appointments in an `ArrayList<Appointment>` and receives the patient and doctor managers through its constructor.
- `bookAppointment(Appointment)`: validates the appointment ID, prevents duplicate IDs, verifies that the patient and doctor exist, checks availability, sets status to Scheduled, and stores the appointment.
- `searchAppointment(String)`: searches by appointment ID.
- `cancelAppointment(String)`: changes an existing appointment's status to Cancelled.
- `checkAvailability(String, String, String)`: checks whether the doctor already has a non-cancelled appointment at the same date and time.
- `displayAppointments()`: displays all appointments.
- `displayScheduledQueue()`: selects scheduled appointments and sorts them by the combined date and time text using bubble sort.
- `isValidAppointmentId(String)`: checks the `APP-YYYY-NNN` pattern.

## 5. Program flow and object relationships

1. `Main` creates one `HospitalSystem`.
2. `HospitalSystem` creates the patient and doctor managers.
3. It passes those managers to `MedicalRecordManager` and `AppointmentManager`, allowing those classes to validate patient and doctor references.
4. The main menu calls the manager that corresponds to the selected operation.
5. Manager classes perform validation and update their respective `ArrayList` collections.
6. Entity objects provide the data displayed by the application.

## 6. Identifier formats

| Entity | Format | Example |
|---|---|---|
| Patient | TG-YYYY-NNN | TG-2026-001 |
| Doctor | DOC-NNN | DOC-001 |
| Medical record | MR-YYYY-DIAG-NNN | MR-2026-CAR-001 |
| Appointment | APP-YYYY-NNN | APP-2026-001 |

The ID checks are implemented with Java regular expressions in the relevant manager classes.

## 7. Running the application

### Requirements
- Java Development Kit (JDK) installed.
- A terminal or command prompt.

### Compile
Run these commands from the project root directory:

```bash
javac -d out src/*.java
```

### Run
On Windows:

```powershell
java -cp out Main
```

On macOS or Linux:

```bash
java -cp out Main
```

The program starts in the terminal and displays the MediTrack main menu.

## 8. Data handling and implementation scope

The current implementation uses Java `ArrayList` collections in memory. Data entered during a run is available while the program remains running. The current source does not save data to a database or files, so the collections are cleared when the application exits.

The current menu supports patient registration/search/update/display; doctor registration/search/update/display; medical-record creation/search/patient-record display; and appointment booking/search/cancellation/display/availability checking/ordered queue display. The current menu does not provide a medical-record update operation or an appointment rescheduling operation.

Dates and times are entered as text. The scheduled queue sorts the combined date and time strings, so users should enter dates consistently in `YYYY-MM-DD` format and times consistently in 24-hour `HH:MM` format.

This documentation describes the implementation in the repository; it does not claim database persistence or functions that are not present in the source.

## 9. Presentation feedback

The lecturer's feedback was: **“Good presentation and good work.”**

No specific technical correction, requested feature, or code change was identified in that feedback. Therefore, no artificial code change is claimed. The final documentation records the feedback accurately while retaining the team's existing implementation.

## 10. Repository

GitHub: https://github.com/amanie-21/MediTrack-First-Part

The repository contains the Java source code. This document explains the responsibilities and interactions of the source files.
