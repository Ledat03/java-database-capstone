package com.project.back_end.services;
import com.project.back_end.models.*;
import com.project.back_end.repo.*;
import com.project.back_end.DTO.*;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import java.time.*;
import java.util.*;
@org.springframework.stereotype.Service
public class PatientService {
    @Autowired private PatientRepository patientRepository;
    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private TokenService tokenService;
    public int createPatient(Patient patient) {
        patient.setPassword(Passwords.hash(patient.getPassword())); patientRepository.save(patient); return 1;
    }
    @Transactional(readOnly=true)
    public ResponseEntity<?> getPatientAppointment(Long id) { return data(appointmentRepository.findByPatientId(id)); }
    @Transactional(readOnly=true)
    public ResponseEntity<?> getPatientAppointment(Long id,Long doctorId) {
        return data(appointmentRepository.findByPatientId(id).stream().filter(a->a.getDoctor().getId().equals(doctorId)).toList());
    }
    private ResponseEntity<?> data(List<Appointment> appointments) {
        return ResponseEntity.ok(Map.of("appointments",appointments.stream().map(AppointmentDTO::from).toList()));
    }
    @Transactional(readOnly=true)
    public ResponseEntity<?> filterByCondition(Long id,String condition) {
        return data(appointmentRepository.findByPatientId(id).stream().filter(a->matches(a,condition)).toList());
    }
    private boolean matches(Appointment a,String condition) {
        return switch(condition) {
            case "past" -> a.getStatus()==1 || a.getAppointmentTime().isBefore(LocalDateTime.now());
            case "future" -> a.getStatus()==0 && a.getAppointmentTime().isAfter(LocalDateTime.now());
            default -> true;
        };
    }
    @Transactional(readOnly=true)
    public ResponseEntity<?> filterByDoctor(Long id,String name) { return data(appointmentRepository.findByDoctorNameContainingIgnoreCaseAndPatientId(name,id)); }
    @Transactional(readOnly=true)
    public ResponseEntity<?> filterByDoctorAndCondition(Long id,String name,String condition) {
        return data(appointmentRepository.findByDoctorNameContainingIgnoreCaseAndPatientId(name,id).stream().filter(a->matches(a,condition)).toList());
    }
    public ResponseEntity<?> getPatientDetails(String token) {
        Patient patient=patientRepository.findByEmail(tokenService.extractEmail(token));
        return patient==null?ResponseEntity.notFound().build():ResponseEntity.ok(Map.of("patient",patient));
    }
}
