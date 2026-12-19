package com.project.back_end.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames={"doctor_id","appointment_time"}))
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="doctor_id") @NotNull
    private Doctor doctor;
    @ManyToOne(optional=false) @JoinColumn(name="patient_id") @NotNull
    private Patient patient;
    @NotNull @Future
    private LocalDateTime appointmentTime;
    @Min(0) @Max(2)
    private int status;
    public Appointment() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public LocalDateTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalDateTime appointmentTime) { this.appointmentTime = appointmentTime; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public LocalDateTime getEndTime() { return appointmentTime == null ? null : appointmentTime.plusHours(1); }
    public LocalDate getAppointmentDate() { return appointmentTime == null ? null : appointmentTime.toLocalDate(); }
    public LocalTime getAppointmentTimeOnly() { return appointmentTime == null ? null : appointmentTime.toLocalTime(); }
}
