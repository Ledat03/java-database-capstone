# Smart Clinic Management System — Database Design

## MySQL Database Design

Database: `cms`. All operational SQL tables use InnoDB, numeric primary keys and foreign-key constraints.

### Table: admin
| Column | Data type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| username | VARCHAR(255) | Not null, unique |
| password | VARCHAR(255) | Not null; salted password hash |

### Table: doctor
| Column | Data type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| name | VARCHAR(100) | Not null |
| specialty | VARCHAR(50) | Not null |
| email | VARCHAR(255) | Not null, unique |
| password | VARCHAR(255) | Not null; salted password hash |
| phone | VARCHAR(10) | Not null; ten digits |

### Table: doctor_available_times
| Column | Data type | Constraints |
|---|---|---|
| doctor_id | BIGINT | Foreign key → doctor(id), not null |
| available_times | VARCHAR(255) | Hour-long HH:mm-HH:mm slot |

A doctor owns multiple recurring availability slots. This is the JPA element collection table (no surrogate key is required).

### Table: patient
| Column | Data type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| name | VARCHAR(100) | Not null |
| email | VARCHAR(255) | Not null, unique |
| password | VARCHAR(255) | Not null; salted password hash |
| phone | VARCHAR(10) | Not null, unique; ten digits |
| address | VARCHAR(255) | Not null |

### Table: appointment
| Column | Data type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| doctor_id | BIGINT | Foreign key → doctor(id), not null |
| patient_id | BIGINT | Foreign key → patient(id), not null |
| appointment_time | DATETIME(6) | Not null; future date for new bookings |
| status | INT | Not null; 0 scheduled, 1 completed, 2 cancelled |

A unique constraint on (doctor_id, appointment_time) and transactional availability checks prevent overlapping bookings. One doctor and one patient can each have many appointments. Patient deletion is restricted by the appointment foreign key. The course's doctor deletion operation removes linked appointments and availability slots first; a production system should instead archive doctor records to preserve medical history. Completed historical records remain available for stored procedure reports.

## MongoDB Collection Design

### Collection: prescriptions

Database `prescriptions`. The MongoDB document uses an ObjectId primary key and a unique `appointmentId` joining it logically to MySQL's appointment record. Each appointment has at most one prescription in this lab. Patient-name snapshots and free-form doctor notes support display; the patient ID remains authoritative in SQL. A production schema may extend this document with medication arrays, refill metadata or pharmacy information.

```json
{
  "_id": {"$oid": "6807dd712725f013281e7201"},
  "patientName": "John Smith",
  "appointmentId": 51,
  "medication": "Example medication",
  "dosage": "Demo dosage",
  "doctorNotes": "Fictional training data"
}
```

The implementation validates required fields; MongoDB is used rather than SQL because prescription notes can evolve independently of the appointment schema.
