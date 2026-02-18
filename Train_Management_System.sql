-- STEP 1: Create Database
CREATE DATABASE IF NOT EXISTS Train_Management_System3;
USE Train_Management_System3;

-- STEP 2: Login Table (Admin/User Login)
CREATE TABLE IF NOT EXISTS login (
    username VARCHAR(20) PRIMARY KEY,
    password VARCHAR(20) NOT NULL
);

INSERT INTO login (username, password) VALUES 
('admin', 'admin'),
('user1', 'pass123'),
('clerk01', 'clerk@123');

-- STEP 3: Passenger Table
CREATE TABLE IF NOT EXISTS passenger (
    CNIC VARCHAR(20) PRIMARY KEY,
    Name VARCHAR(50) NOT NULL,
    Gender VARCHAR(10),
    Phone VARCHAR(15),
    Nationality VARCHAR(30),
    Address VARCHAR(100)
);

-- Sample Insert
INSERT INTO passenger (CNIC, Name, Gender, Phone, Nationality, Address)
VALUES
('35202-1234567-1', 'Ali Raza', 'Male', '03001234567', 'Pakistani', 'Gulshan, Karachi'),
('35201-2345678-2', 'Ayesha Khan', 'Female', '03111234567', 'Pakistani', 'Model Town, Lahore'),
('35203-3456789-3', 'Ahmed Butt', 'Male', '03211234567', 'Pakistani', 'Saddar, Rawalpindi'),
('35204-4567890-4', 'Fatima Noor', 'Female', '03331234567', 'Pakistani', 'Peoples Colony, Faisalabad'),
('35205-5678901-5', 'Bilal Ahmed', 'Male', '03451234567', 'Pakistani', 'Cantt, Multan');

-- STEP 4: Train Table
CREATE TABLE IF NOT EXISTS train (
    Train_ID VARCHAR(10) PRIMARY KEY,
    Train_Name VARCHAR(50) NOT NULL,
    Source VARCHAR(40),
    Destination VARCHAR(40),
    Arrival_Time VARCHAR(20),
    Departure_Time VARCHAR(20),
    Days_Operating VARCHAR(50)
);

-- Sample Insert
INSERT INTO train VALUES 
('T001', 'Green Line Express', 'Karachi', 'Islamabad', '07:00 AM', '08:00 PM', 'Mon,Wed,Fri'),
('T002', 'Awam Express', 'Lahore', 'Karachi', '06:00 AM', '09:00 PM', 'Daily'),
('T003', 'Tezgam', 'Rawalpindi', 'Karachi', '09:00 AM', '10:00 PM', 'Tue,Thu,Sat'),
('T004', 'Millat Express', 'Faisalabad', 'Multan', '01:00 PM', '05:00 PM', 'Daily'),
('T005', 'Khyber Mail', 'Peshawar', 'Karachi', '10:00 AM', '08:00 AM', 'Daily');

-- STEP 5: Reservation Table
CREATE TABLE IF NOT EXISTS reservation (
    PNR VARCHAR(15) PRIMARY KEY,
    Ticket_Number VARCHAR(20),
    CNIC VARCHAR(20),
    Train_ID VARCHAR(10),
    Train_Name VARCHAR(50),
    Source VARCHAR(40),
    Destination VARCHAR(40),
    Date VARCHAR(20),
    Class VARCHAR(20),
    Price VARCHAR(20),
    Arrival_Time VARCHAR(20),
    Departure_Time VARCHAR(20),
    FOREIGN KEY (CNIC) REFERENCES passenger(CNIC) ON DELETE CASCADE,
    FOREIGN KEY (Train_ID) REFERENCES train(Train_ID) ON DELETE CASCADE
);

-- Sample Insert
INSERT INTO reservation VALUES
('PNR-101001', 'TIC-001', '35202-1234567-1', 'T001', 'Green Line Express', 'Karachi', 'Islamabad', '2025-06-20', 'Business', 'Rs.25000', '07:00 AM', '08:00 PM'),
('PNR-101002', 'TIC-002', '35201-2345678-2', 'T002', 'Awam Express', 'Lahore', 'Karachi', '2025-06-18', 'Economy', 'Rs.9500', '06:00 AM', '09:00 PM'),
('PNR-101003', 'TIC-003', '35203-3456789-3', 'T003', 'Tezgam', 'Rawalpindi', 'Karachi', '2025-06-25', 'Business', 'Rs.18000', '09:00 AM', '10:00 PM'),
('PNR-101004', 'TIC-004', '35204-4567890-4', 'T004', 'Millat Express', 'Faisalabad', 'Multan', '2025-06-22', 'Economy', 'Rs.4000', '01:00 PM', '05:00 PM'),
('PNR-101005', 'TIC-005', '35205-5678901-5', 'T005', 'Khyber Mail', 'Peshawar', 'Karachi', '2025-06-24', 'Business', 'Rs.23000', '10:00 AM', '08:00 AM');

-- STEP 6: Cancellation Table
CREATE TABLE IF NOT EXISTS cancel (
    PNR VARCHAR(15) PRIMARY KEY,
    Name VARCHAR(50),
    Cancel_Reason VARCHAR(100),
    Train_ID VARCHAR(10),
    Source VARCHAR(40),
    Destination VARCHAR(40),
    Date VARCHAR(20),
    FOREIGN KEY (PNR) REFERENCES reservation(PNR) ON DELETE CASCADE,
    FOREIGN KEY (Train_ID) REFERENCES train(Train_ID) ON DELETE SET NULL
);

-- Sample Insert
INSERT INTO cancel VALUES 
('PNR-101004', 'Fatima Noor', 'Family Emergency', 'T004', 'Faisalabad', 'Multan', '2025-06-22'),
('PNR-101005', 'Bilal Ahmed', 'Official Duty Cancelled', 'T005', 'Peshawar', 'Karachi', '2025-06-24');

-- STEP 7: Payment Table
CREATE TABLE IF NOT EXISTS payment (
    Payment_ID INT AUTO_INCREMENT PRIMARY KEY,
    PNR VARCHAR(15),
    CNIC VARCHAR(20),
    Amount_Paid VARCHAR(20),
    Payment_Date VARCHAR(20),
    Payment_Method VARCHAR(20),
    FOREIGN KEY (PNR) REFERENCES reservation(PNR) ON DELETE CASCADE,
    FOREIGN KEY (CNIC) REFERENCES passenger(CNIC) ON DELETE CASCADE
);

-- Sample Insert
INSERT INTO payment (PNR, CNIC, Amount_Paid, Payment_Date, Payment_Method) VALUES 
('PNR-101001', '35202-1234567-1', '25000', '2025-06-15', 'Cash'),
('PNR-101002', '35201-2345678-2', '9500', '2025-06-12', 'Credit Card'),
('PNR-101003', '35203-3456789-3', '18000', '2025-06-20', 'Online'),
('PNR-101004', '35204-4567890-4', '4000', '2025-06-18', 'Cash');

-- Verify
SELECT * FROM reservation;
SELECT * FROM payment;
SHOW TABLES;
