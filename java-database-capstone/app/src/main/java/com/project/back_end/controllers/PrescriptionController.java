package com.project.back_end.controllers;
import com.project.back_end.models.*;
import com.project.back_end.repo.*;
import com.project.back_end.DTO.*;
import com.project.back_end.services.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.*;
import java.util.*;
@RestController
@RequestMapping("${api.path}prescription")
public class PrescriptionController {
    @Autowired private Service service;
    @Autowired private TokenService tokenService;
    private ResponseEntity<?> message(int code,String text) { return ResponseEntity.status(code).body(Map.of("message",text)); }
    private boolean valid(String token,String role) { return tokenService.validateToken(token,role); }
    @Autowired private PrescriptionService prescriptionService;
    @Autowired private AppointmentRepository appointments;
    @Autowired private DoctorRepository doctors;
    @Autowired private PatientRepository patients;
    private boolean owns(Long id,String token,String role) {
        if(!valid(token,role)) return false;
        var a=appointments.findById(id);
        if(a.isEmpty()) return false;
        String email=tokenService.extractEmail(token);
        return role.equals("doctor")?a.get().getDoctor().getEmail().equals(email):a.get().getPatient().getEmail().equals(email);
    }
    @PostMapping("/{token}")
    public ResponseEntity<?> savePrescription(@Valid @RequestBody Prescription prescription,@PathVariable String token) {
        if(!owns(prescription.getAppointmentId(),token,"doctor")) return message(403,"Not authorized");
        return prescriptionService.savePrescription(prescription);
    }
    @GetMapping("/{appointmentId}/{token}")
    public ResponseEntity<?> getPrescription(@PathVariable Long appointmentId,@PathVariable String token) {
        if(!owns(appointmentId,token,"doctor")&&!owns(appointmentId,token,"patient")) return message(403,"Not authorized");
        return prescriptionService.getPrescription(appointmentId);
    }
}
