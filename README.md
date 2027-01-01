# MediTrack – Hospital Patient Record and Appointment Management System

**Course:** CS2010 – Object-Oriented Programming (Java)  
**Institution:** SIT  
**Team:** Mechanical Engineering Group 1

MediTrack is a Java console application for managing basic hospital information, including patients, doctors, medical records, and appointments.

## Team members

1. Amanuel Tilahun Bisema
2. Abdulhak Kedir Omer
3. Yasin Woticha Nure
4. Greaterthan Abebe Sarmiso
5. Hachalu Taressa Bekele

## Features

- Register, search, update, and display patient information.
- Register, search, update, display, and remove doctor information through the manager class; search doctors by specialization.
- Create and search medical records, and display records for a patient.
- Book, search, cancel, and display appointments.
- Check a doctor's availability for a date and time.
- Display the scheduled appointment queue in date/time order.
- Validate entity ID formats and check referenced patient/doctor records when creating appointments and medical records.

## Technology and project structure

- Java
- Object-oriented design
- `ArrayList` collections for in-memory data management
- Java regular expressions for ID-format validation
- `Scanner` for console input

Source files are in `src/`:
- Entity classes: `Patient`, `Doctor`, `MedicalRecord`, `Appointment`
- Manager classes: `PatientManager`, `DoctorManager`, `MedicalRecordManager`, `AppointmentManager`
- System coordination: `HospitalSystem`
- Console interface and application entry point: `Main`

## Requirements

Install a Java Development Kit (JDK). No external libraries or build tool are required by the current source.

## Compile and run

Open a terminal in the project root directory.

Compile:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

The application runs in the terminal. Follow the displayed menu and enter the requested information.

## Data storage

The current application stores information in in-memory `ArrayList` collections. Data is available during the running session and is not retained after the program exits.

## Documentation

See [CODE_DOCUMENTATION.md](CODE_DOCUMENTATION.md) for:
- Source-file and class responsibilities
- Method descriptions
- Object relationships and program flow
- Identifier formats
- Build and run instructions
- Current implementation scope and presentation feedback

## Presentation feedback

The lecturer's feedback was: “Good presentation and good work.” No specific technical corrections or additional features were requested, so this README does not claim unrequested code changes.

## GitHub repository

https://github.com/amanie-21/MediTrack-First-Part
