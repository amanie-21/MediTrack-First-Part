# MediTrack — Hospital Patient Record and Appointment Management System

A beginner-readable Java web application for the CS2010 Object-Oriented Programming group project.
The web interface is built with Spring Boot, Spring MVC and Thymeleaf. The core project logic remains in Java domain classes and manager classes.

## Team and original module ownership

| Member | Original responsibility |
|---|---|
| Amanuel Tilahun Bisema | `HospitalSystem`, application integration and main web controller |
| Abdulhak Kedir Omer | `Patient`, `PatientManager` |
| Hachalu Taressa Bekele | `Doctor`, `DoctorManager` |
| Yasin Woticha Nure | `MedicalRecord`, `MedicalRecordManager` |
| Greaterthan Abebe Sarmiso | `Appointment`, `AppointmentManager` |

This table records the agreed module plan. Each member should review, understand, and make commits only for work they actually complete.

## Requirements

- Java 17 or newer
- Maven 3.8+
- Internet connection on the first build so Maven can download dependencies

## Run locally

Windows PowerShell:

```powershell
$env:APP_ADMIN_EMAIL="admin@meditrack.local"
$env:APP_ADMIN_PASSWORD="Choose-A-Strong-Local-Password"
mvn spring-boot:run
```

Linux/macOS:

```bash
export APP_ADMIN_EMAIL="admin@meditrack.local"
export APP_ADMIN_PASSWORD="Choose-A-Strong-Local-Password"
mvn spring-boot:run
```

Open http://localhost:8080 and sign in using the environment values above.

To build an executable JAR:

```bash
mvn clean package
java -jar target/app.jar
```

Render can run the application using the included `Dockerfile`. Set `APP_ADMIN_EMAIL` and `APP_ADMIN_PASSWORD` as Render environment variables. The server reads Render's `PORT` variable.

## Main functions

- Dashboard counts for patients, doctors, records and scheduled appointments.
- Register, search and update patient/doctor information where implemented in the manager/controller.
- Create and view medical records linked to registered patients and doctors.
- Book, search and cancel appointments.
- Prevent booking the same doctor at the same date and time when an active appointment already exists.
- Keep cancelled appointments in the list with their cancelled status.

## Important limitations — read before submission

1. The current manager classes use Java `ArrayList` collections. Data is held in application memory and is reset when the server restarts. This is a classroom prototype, not a production hospital record system.
2. The SQL files included in the source archive are design/reference scripts; the current application does not connect them to a database.
3. The billing, pharmacy, laboratory, triage, audit and print templates are interface mockups, not complete working modules. The implemented scope is patients, doctors, medical records and appointments.
4. This project is not suitable for real patient data or public clinical use. It has a simple session-based demonstration login, not production-grade authentication or authorization.
5. Automated integration tests have not yet been added. Run the application and manually verify each workflow before presenting it.

## Suggested manual acceptance test

1. Sign in.
2. Register a patient with an ID such as `TG-2026-002`.
3. Register a doctor with an ID such as `DOC-002`.
4. Create a medical record referencing those two IDs.
5. Book an appointment for that patient and doctor.
6. Try to book the same doctor at the same date and time; the second booking should be rejected.
7. Cancel the first appointment and verify that its status changes to Cancelled.
8. Restart the server and observe the current in-memory storage limitation.

## Git collaboration

Use the existing shared repository and preserve its historical commits. Do not backdate commits or attribute work to another person. Each student should use their own GitHub account and commit identity for work they personally review and complete. A push may contain one or more commits; a commit is not the same thing as a push.
