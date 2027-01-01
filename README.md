# MediTrack

## Hospital Patient Record and Appointment Management System

MediTrack is a Java web application developed for the CS2010 Object-Oriented Programming group project at SIT. It helps manage patient information, doctor information, medical records, and appointments in one system.

## Team Members

| Name | Main Responsibility |
|---|---|
| Amanuel Tilahun Bisema | HospitalSystem and application integration |
| Abdulhak Kedir Omer | Patient and PatientManager |
| Hachalu Taressa Bekele | Doctor and DoctorManager |
| Yasin Woticha Nure | MedicalRecord and MedicalRecordManager |
| Greaterthan Abebe Sarmiso | Appointment and AppointmentManager |

## Technologies Used

- Java 17
- Spring Boot 3.3.5
- Spring MVC
- Thymeleaf
- Spring JDBC
- H2 Database
- Maven
- HTML and CSS

## Main Features

### Patient Management
- Register patients.
- Search for patients.
- Update patient information.
- View registered patients.

### Doctor Management
- Register doctors.
- Search for doctors.
- Update doctor information.
- View registered doctors.

### Medical Record Management
- Create medical records.
- Link records to patients and doctors.
- Search and view medical records.

### Appointment Management
- Book appointments.
- Search for appointments.
- Check doctor availability.
- Prevent appointment time conflicts.
- Cancel appointments.
- Keep cancelled appointments in the system.
- Allow cancelled time slots to be booked again.
- Display scheduled appointments in order.

## ID Formats

| Type | Format | Example |
|---|---|---|
| Patient | TG-YYYY-NNN | TG-2026-001 |
| Doctor | DOC-NNN | DOC-001 |
| Medical Record | MR-YYYY-DIAG-NNN | MR-2026-CAR-001 |
| Appointment | APP-YYYY-NNN | APP-2026-001 |

## Database

MediTrack uses an H2 file-based database.

Patient information, doctor information, medical records, and appointments are stored in the database and remain available after the application restarts.

The database is stored in the `data` folder.

## Requirements

- Java 17 or newer
- Maven 3.8 or newer
- Internet connection for the first build

## How to Run

Clone the project:

```bash
git clone -b meditrack-chronological https://github.com/amanie-21/MediTrack-First-Part.git
```

Open the project folder:

```bash
cd MediTrack-First-Part
```

Build the application:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/app.jar
```

Open the application in your browser:

```text
http://localhost:8080/login
```

If port 8080 is already in use, run:

```bash
java -jar target/app.jar --server.port=8081
```

Then open:

```text
http://localhost:8081/login
```

## Login

Default local demonstration account:

- Email: `admin@meditrack.local`
- Password: `ChangeThisLocalPassword!`

The login details can be changed using the `APP_ADMIN_EMAIL` and `APP_ADMIN_PASSWORD` environment variables.

## Project Verification

The application has been built successfully and its main workflows have been tested manually.

The manual checks included:

- Patient registration and database persistence.
- Doctor registration and database persistence.
- Medical record creation and database persistence.
- Appointment booking and database persistence.
- Prevention of appointment conflicts.
- Appointment cancellation.
- Reuse of cancelled appointment time slots.
- Searching for cancelled appointments.

Automated integration tests have not yet been added.

