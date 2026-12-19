# User Stories — Smart Clinic Management System

## User Story Template

**Title:** _As a [user role], I want [feature/goal], so that [reason]._

**Acceptance Criteria:** 1. [Criteria 1] 2. [Criteria 2] 3. [Criteria 3]

**Priority:** [High/Medium/Low]  
**Story Points:** [Estimated Effort in Points]  
**Notes:** [Additional information or edge cases]

## Admin

### ADMIN-01: Log in securely

**Title:** _As a admin, I want to log in securely, so that I can manage the platform securely._

**Acceptance Criteria:**

1. Valid username and password return a signed token.
2. Invalid credentials are rejected.
3. Restricted actions require the admin role.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### ADMIN-02: Log out

**Title:** _As a admin, I want to log out, so that I can protect system access._

**Acceptance Criteria:**

1. Logout removes the browser token.
2. The browser returns to the role selector.
3. An unauthenticated session cannot manage doctors.

**Priority:** High  
**Story Points:** 2  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### ADMIN-03: Add doctors

**Title:** _As a admin, I want to add doctors, so that I can maintain the doctor's directory._

**Acceptance Criteria:**

1. The form accepts required contact details, specialty and availability.
2. Invalid fields or duplicate email are rejected.
3. A new doctor appears in the directory.

**Priority:** High  
**Story Points:** 5  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### ADMIN-04: Delete a doctor profile

**Title:** _As a admin, I want to delete a doctor profile, so that I can remove unavailable providers._

**Acceptance Criteria:**

1. The admin selects a doctor and confirms deletion.
2. The server checks the admin token and removes dependent appointments and slots.
3. The doctor no longer appears in search results.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### ADMIN-05: Run monthly appointment reports

**Title:** _As a admin, I want to run monthly appointment reports, so that I can track clinic utilization._

**Acceptance Criteria:**

1. The report accepts a month and year.
2. It counts appointment patients per doctor from MySQL.
3. The highest-count doctor is returned.

**Priority:** Medium  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

## Patient

### PATIENT-01: View doctors without logging in

**Title:** _As a patient, I want to view doctors without logging in, so that I can explore clinic options._

**Acceptance Criteria:**

1. The public doctor directory displays name, specialty and slots.
2. Name, specialty and time filters return matching doctors.
3. Booking prompts the patient to log in.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### PATIENT-02: Sign up with email and password

**Title:** _As a patient, I want to sign up with email and password, so that I can create an account for bookings._

**Acceptance Criteria:**

1. Required contact fields are validated.
2. Duplicate email or phone is rejected.
3. A new account can log in.

**Priority:** High  
**Story Points:** 5  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### PATIENT-03: Log in

**Title:** _As a patient, I want to log in, so that I can manage my bookings._

**Acceptance Criteria:**

1. Correct email and password return a patient token.
2. Incorrect credentials return 401.
3. The logged-in directory enables booking.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### PATIENT-04: Log out

**Title:** _As a patient, I want to log out, so that I can secure my account._

**Acceptance Criteria:**

1. Logout removes session information.
2. Protected appointment endpoints reject missing/invalid tokens.
3. The visitor can still browse doctors.

**Priority:** High  
**Story Points:** 2  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### PATIENT-05: Book a one-hour appointment

**Title:** _As a patient, I want to book a one-hour appointment, so that I can consult a doctor._

**Acceptance Criteria:**

1. A logged-in patient selects a future available time slot.
2. The backend prevents conflicting appointments.
3. Successful bookings appear in the patient's appointment list.

**Priority:** High  
**Story Points:** 8  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### PATIENT-06: View upcoming appointments

**Title:** _As a patient, I want to view upcoming appointments, so that I can prepare for consultations._

**Acceptance Criteria:**

1. The patient sees only their own bookings.
2. The future filter shows upcoming scheduled appointments.
3. The list displays doctor, date and start time.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

## Doctor

### DOCTOR-01: Log into the doctor portal

**Title:** _As a doctor, I want to log into the doctor portal, so that I can manage appointments._

**Acceptance Criteria:**

1. Valid credentials return a doctor token.
2. Invalid credentials are rejected.
3. The dashboard is authorized for doctors only.

**Priority:** High  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### DOCTOR-02: Log out

**Title:** _As a doctor, I want to log out, so that I can protect patient information._

**Acceptance Criteria:**

1. The token is removed from browser storage.
2. The role selector is displayed.
3. Other roles cannot access the doctor dashboard.

**Priority:** High  
**Story Points:** 2  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### DOCTOR-03: View my appointment calendar

**Title:** _As a doctor, I want to view my appointment calendar, so that I can stay organized._

**Acceptance Criteria:**

1. The list displays only appointments assigned to the doctor.
2. The doctor can filter by date or patient name.
3. The list includes patient and appointment details.

**Priority:** High  
**Story Points:** 5  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### DOCTOR-04: Mark unavailability

**Title:** _As a doctor, I want to mark unavailability, so that I can show patients only available time slots._

**Acceptance Criteria:**

1. The doctor may update their recurring availability profile.
2. Booking verifies the current availability and prevents overlaps.
3. Removed slots no longer appear in the doctor directory.

**Priority:** High  
**Story Points:** 5  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### DOCTOR-05: Update specialization and contact information

**Title:** _As a doctor, I want to update specialization and contact information, so that I can keep my profile current._

**Acceptance Criteria:**

1. The doctor can update only their own profile.
2. Contact information is validated.
3. The updated specialty and phone appear in the directory.

**Priority:** Medium  
**Story Points:** 3  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.

### DOCTOR-06: View patient details

**Title:** _As a doctor, I want to view patient details, so that I can prepare for visits._

**Acceptance Criteria:**

1. Clicking a patient opens appointment history for that doctor.
2. The record includes appointment dates and prescriptions.
3. The doctor cannot retrieve another doctor's private appointment records.

**Priority:** High  
**Story Points:** 5  
**Notes:** Use fictional demo records; enforce role and ownership checks when applicable.
