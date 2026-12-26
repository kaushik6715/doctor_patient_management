# MySQL Database Schema Design
## Doctor Patient Management System

### 1. Users Table

Stores login and authentication details for all users.

| Column | Data Type | Constraint |
|---|---|---|
| user_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| username | VARCHAR(100) | NOT NULL |
| email | VARCHAR(150) | UNIQUE |
| password | VARCHAR(255) | NOT NULL |
| role | ENUM('ADMIN','DOCTOR','PATIENT') | NOT NULL |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP |

### 2. Doctors Table

Stores doctor information.

| Column | Data Type | Constraint |
|---|---|---|
| doctor_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| user_id | INT | FOREIGN KEY |
| specialization | VARCHAR(100) | NOT NULL |
| phone | VARCHAR(15) | |
| experience | INT | |

### 3. Patients Table

Stores patient information.

| Column | Data Type | Constraint |
|---|---|---|
| patient_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| user_id | INT | FOREIGN KEY |
| date_of_birth | DATE | |
| gender | VARCHAR(20) | |
| phone | VARCHAR(15) | |
| address | TEXT | |

### 4. Appointments Table

Stores appointment details between doctors and patients.

| Column | Data Type | Constraint |
|---|---|---|
| appointment_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| doctor_id | INT | FOREIGN KEY |
| patient_id | INT | FOREIGN KEY |
| appointment_date | DATE | NOT NULL |
| appointment_time | TIME | NOT NULL |
| status | VARCHAR(30) | DEFAULT 'PENDING' |
| reason | TEXT | |

### 5. Medical Records Table

Stores patient medical history and diagnosis.

| Column | Data Type | Constraint |
|---|---|---|
| record_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| patient_id | INT | FOREIGN KEY |
| doctor_id | INT | FOREIGN KEY |
| diagnosis | TEXT | |
| treatment | TEXT | |
| record_date | DATE | |

### 6. Prescriptions Table

Stores prescriptions issued by doctors.

| Column | Data Type | Constraint |
|---|---|---|
| prescription_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| patient_id | INT | FOREIGN KEY |
| doctor_id | INT | FOREIGN KEY |
| medication | VARCHAR(255) | NOT NULL |
| dosage | VARCHAR(100) | |
| instructions | TEXT | |
| prescription_date | DATE | |

### 7. Database Relationships

- One User can have one Doctor or Patient profile.
- One Doctor can manage multiple Appointments.
- One Patient can book multiple Appointments.
- One Patient can have multiple Medical Records.
- One Doctor can create multiple Medical Records.
- One Doctor can issue multiple Prescriptions.
- One Patient can receive multiple Prescriptions.

### Database Technology

- Database: MySQL
- Primary Keys: AUTO_INCREMENT integer identifiers
- Foreign Keys: Used to maintain referential integrity
- Storage Engine: InnoDB
