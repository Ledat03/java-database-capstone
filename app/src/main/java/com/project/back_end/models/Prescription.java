package com.project.back_end.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="prescriptions")
public class Prescription {
    @org.springframework.data.annotation.Id
    private String id;
    @NotNull @Size(min=3,max=100)
    private String patientName;
    @NotNull @org.springframework.data.mongodb.core.index.Indexed(unique=true)
    private Long appointmentId;
    @NotNull @Size(min=3,max=100)
    private String medication;
    @NotBlank
    private String dosage;
    @Size(max=200)
    private String doctorNotes;
    public Prescription() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public String getMedication() { return medication; }
    public void setMedication(String medication) { this.medication = medication; }
    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public String getDoctorNotes() { return doctorNotes; }
    public void setDoctorNotes(String doctorNotes) { this.doctorNotes = doctorNotes; }

}
