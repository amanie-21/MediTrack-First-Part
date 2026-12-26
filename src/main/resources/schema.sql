
CREATE TABLE IF NOT EXISTS patients (
    patient_id VARCHAR(32) PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(32) NOT NULL,
    phone_number VARCHAR(64) NOT NULL
);

CREATE TABLE IF NOT EXISTS doctors (
    doctor_id VARCHAR(32) PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    specialization VARCHAR(128) NOT NULL,
    phone_number VARCHAR(64) NOT NULL
);

CREATE TABLE IF NOT EXISTS medical_records (
    record_id VARCHAR(64) PRIMARY KEY,
    patient_id VARCHAR(32) NOT NULL,
    doctor_id VARCHAR(32) NOT NULL,
    diagnosis VARCHAR(1000) NOT NULL,
    treatment VARCHAR(2000) NOT NULL,
    record_date VARCHAR(32) NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id VARCHAR(32) PRIMARY KEY,
    patient_id VARCHAR(32) NOT NULL,
    doctor_id VARCHAR(32) NOT NULL,
    appointment_date VARCHAR(32) NOT NULL,
    appointment_time VARCHAR(16) NOT NULL,
    status VARCHAR(32) NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);
