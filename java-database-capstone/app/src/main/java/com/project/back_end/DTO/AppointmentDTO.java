package com.project.back_end.DTO;
import java.time.*;
import com.project.back_end.models.Appointment;
public record AppointmentDTO(Long id, Long doctorId, String doctorName, Long patientId,
    String patientName, String patientEmail, String patientPhone, String patientAddress,
    LocalDateTime appointmentTime, int status, LocalDate appointmentDate,
    LocalTime appointmentTimeOnly, LocalDateTime endTime) {
    public static AppointmentDTO from(Appointment a) {
        return new AppointmentDTO(a.getId(), a.getDoctor().getId(), a.getDoctor().getName(),
            a.getPatient().getId(), a.getPatient().getName(), a.getPatient().getEmail(),
            a.getPatient().getPhone(), a.getPatient().getAddress(), a.getAppointmentTime(),
            a.getStatus(), a.getAppointmentDate(), a.getAppointmentTimeOnly(), a.getEndTime());
    }
}
