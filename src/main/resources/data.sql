-- Insert 10 sample patients for development/testing
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Aarav Sharma', 'aarav.sharma1@example.com', '1990-02-14', 'Male', 'A_POSITIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Sneha Kapoor', 'sneha.kapoor2@example.com', '1988-06-03', 'Female', 'O_POSITIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Rohit Verma', 'rohit.verma3@example.com', '1979-11-21', 'Male', 'B_POSITIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Pooja Mehta', 'pooja.mehta4@example.com', '1995-07-09', 'Female', 'AB_POSITIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Vikram Singh', 'vikram.singh5@example.com', '1982-12-30', 'Male', 'O_NEGATIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Neha Joshi', 'neha.joshi6@example.com', '1993-03-17', 'Female', 'A_NEGATIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Karan Patel', 'karan.patel7@example.com', '1987-09-26', 'Male', 'B_NEGATIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Anjali Rao', 'anjali.rao8@example.com', '1991-05-05', 'Female', 'AB_NEGATIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Siddharth Nair', 'siddharth.nair9@example.com', '1985-10-12', 'Male', 'O_POSITIVE');
INSERT INTO patient (name, email, date_of_birth, gender, blood_group) VALUES ('Maya Iyer', 'maya.iyer10@example.com', '1996-08-01', 'Female', 'A_POSITIVE');

-- Insert 5 sample doctors for development/testing
INSERT INTO doctor (name, email, specialization) VALUES ('Dr. Arjun Malhotra', 'abc@gmail.com', 'Cardiology');
INSERT INTO doctor (name, email, specialization) VALUES ('Dr. Kavita Desai', 'edf@gmail.com', 'Neurology');
INSERT INTO doctor (name, email, specialization) VALUES ('Dr. Ramesh Gupta','fgh@gmail.com', 'Orthopedics');

-- Insert 10 sample appointments for development/testing
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2024-07-15 10:30:00', 'Regular Checkup', 1, 1);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2024-08-05 09:00:00', 'Neurology Consultation', 2, 2);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2024-09-12 14:15:00', 'Orthopedic Follow-up', 3, 3);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2024-10-01 11:45:00', 'Cardio Review', 4, 1);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2024-11-20 16:00:00', 'Migraine Evaluation', 5, 2);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2025-01-10 08:30:00', 'Knee Pain Assessment', 6, 3);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2025-02-18 13:00:00', 'Annual Physical', 7, 1);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2025-03-22 15:30:00', 'Seizure Follow-up', 8, 2);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2025-04-05 10:00:00', 'Back Pain', 9, 3);
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES ('2025-05-14 09:45:00', 'Heart Health Check', 10, 1);
