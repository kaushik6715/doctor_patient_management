# User Stories – Doctor Patient Management System

## 1. Admin User Stories

### US-ADM-01: Secure Admin Login
**User Story:**  
As an Admin, I want to log in securely so that I can access and manage the system.

**Acceptance Criteria:**
- Admin must enter a valid username and password.
- The system must authenticate the credentials.
- Invalid credentials must display an appropriate error message.
- Successful login must redirect the Admin to the dashboard.

**Priority:** High  
**Story Points:** 3

### US-ADM-02: Manage Doctor Accounts
**User Story:**  
As an Admin, I want to add, update, and remove doctor accounts so that doctor information remains accurate and updated.

**Acceptance Criteria:**
- Admin must be able to add a doctor with required details.
- Admin must be able to update existing doctor information.
- Admin must be able to remove a doctor account.
- The system must validate mandatory fields before saving.

**Priority:** High  
**Story Points:** 5

### US-ADM-03: Manage Patient Accounts
**User Story:**  
As an Admin, I want to manage patient accounts so that patient records remain accurate and organized.

**Acceptance Criteria:**
- Admin must be able to view registered patients.
- Admin must be able to update patient information.
- Admin must be able to deactivate or remove patient accounts.
- The system must display updated patient information.

**Priority:** High  
**Story Points:** 5

### US-ADM-04: Monitor Appointments
**User Story:**  
As an Admin, I want to monitor all appointments so that the hospital scheduling process runs smoothly.

**Acceptance Criteria:**
- Admin must be able to view all appointments.
- Appointment details must include patient, doctor, date, and status.
- Admin must be able to identify pending, confirmed, and cancelled appointments.
- The system must display the latest appointment information.

**Priority:** High  
**Story Points:** 5

### US-ADM-05: Generate Reports
**User Story:**  
As an Admin, I want to generate system reports so that I can monitor hospital activities and performance.

**Acceptance Criteria:**
- Admin must be able to view appointment reports.
- Reports must display relevant patient and doctor information.
- Reports must provide accurate information from the database.
- Admin must be able to filter reports using available criteria.

**Priority:** Medium  
**Story Points:** 5

### US-ADM-06: Manage User Roles and Permissions
**User Story:**  
As an Admin, I want to manage user roles and permissions so that system access remains secure.

**Acceptance Criteria:**
- Admin must be able to assign appropriate roles to users.
- The system must distinguish Admin, Doctor, and Patient roles.
- Users must access only the features permitted for their roles.
- Unauthorized access attempts must be restricted.

**Priority:** High  
**Story Points:** 8

---

## 2. Doctor User Stories

### US-DOC-01: Secure Doctor Login
**User Story:**  
As a Doctor, I want to log in securely so that I can access my personalized dashboard.

**Acceptance Criteria:**
- Doctor must enter valid login credentials.
- The system must verify the credentials.
- Invalid credentials must display an error message.
- Successful authentication must redirect the Doctor to the dashboard.

**Priority:** High  
**Story Points:** 3

### US-DOC-02: View Patient List
**User Story:**  
As a Doctor, I want to view my patient list so that I can manage patient information efficiently.

**Acceptance Criteria:**
- Doctor must be able to view the list of associated patients.
- Patient details must include available basic information.
- The system must display accurate patient records.
- Doctor must not access unauthorized patient information.

**Priority:** High  
**Story Points:** 3

### US-DOC-03: View Patient Medical History
**User Story:**  
As a Doctor, I want to view patient medical histories so that I can provide appropriate treatment.

**Acceptance Criteria:**
- Doctor must be able to select a patient.
- The system must display the patient's available medical history.
- Medical records must be associated with the correct patient.
- Unauthorized users must not access medical records.

**Priority:** High  
**Story Points:** 5

### US-DOC-04: Manage Appointments
**User Story:**  
As a Doctor, I want to manage my appointments so that I can organize my consultation schedule.

**Acceptance Criteria:**
- Doctor must be able to view scheduled appointments.
- Appointment details must include patient information and consultation date.
- Doctor must be able to update appointment status where permitted.
- Updated appointment information must be reflected in the system.

**Priority:** High  
**Story Points:** 5

### US-DOC-05: Create and Update Prescriptions
**User Story:**  
As a Doctor, I want to create and update patient prescriptions so that patients receive proper medication instructions.

**Acceptance Criteria:**
- Doctor must be able to select the appropriate patient.
- Doctor must be able to enter medication and dosage details.
- The system must save the prescription against the correct patient.
- Doctor must be able to view and update existing prescriptions where permitted.

**Priority:** High  
**Story Points:** 5

---

## 3. Patient User Stories

### US-PAT-01: Patient Registration and Login
**User Story:**  
As a Patient, I want to register and log in securely so that I can access my personal account.

**Acceptance Criteria:**
- New patients must be able to register with required details.
- The system must validate mandatory registration fields.
- Registered patients must be able to log in using valid credentials.
- Invalid login attempts must display an appropriate error message.

**Priority:** High  
**Story Points:** 5

### US-PAT-02: View Available Doctors
**User Story:**  
As a Patient, I want to view available doctors so that I can choose a suitable doctor for consultation.

**Acceptance Criteria:**
- Patient must be able to view the available doctors list.
- Doctor profiles must display name, specialization, and qualification.
- The system must display accurate doctor information.
- Patient must be able to identify a suitable doctor.

**Priority:** High  
**Story Points:** 3

### US-PAT-03: Book Appointments
**User Story:**  
As a Patient, I want to book appointments with doctors so that I can receive medical consultations.

**Acceptance Criteria:**
- Patient must be able to select an available doctor.
- Patient must be able to choose an available appointment date and time.
- The system must save the appointment details.
- Successful booking must generate an appointment confirmation.

**Priority:** High  
**Story Points:** 5

### US-PAT-04: View Medical History
**User Story:**  
As a Patient, I want to view my medical history so that I can track my previous medical records.

**Acceptance Criteria:**
- Patient must be able to access personal medical records.
- The system must display medical history associated with the logged-in patient.
- Patient must not access another patient's medical records.
- The system must display available records accurately.

**Priority:** Medium  
**Story Points:** 5

### US-PAT-05: View Prescriptions
**User Story:**  
As a Patient, I want to view my prescriptions so that I can follow the doctor's medication instructions.

**Acceptance Criteria:**
- Patient must be able to view prescriptions issued by doctors.
- Prescription details must include medication and dosage information.
- The system must display prescriptions belonging to the logged-in patient.
- Patient must not be allowed to modify doctor-issued prescriptions.

**Priority:** High  
**Story Points:** 3

### US-PAT-06: Cancel or Reschedule Appointments
**User Story:**  
As a Patient, I want to cancel or reschedule my appointments so that I can manage my consultation availability.

**Acceptance Criteria:**
- Patient must be able to view booked appointments.
- Patient must be able to cancel an eligible appointment.
- Patient must be able to request or select another available appointment slot.
- The system must update the appointment status after a successful operation.

**Priority:** Medium  
**Story Points:** 5

---

## Summary

| Role | Number of User Stories |
|---|---:|
| Admin | 6 |
| Doctor | 5 |
| Patient | 6 |
| **Total** | **17** |

Every user story includes:
- Unique Story ID
- Descriptive Title
- User Story
- Acceptance Criteria
- Priority
- Story Points

**Project:** Doctor Patient Management System  
**Repository:** https://github.com/kaushik6715/doctor_patient_management
