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
@RequestMapping("/patient")
public class PatientController {
    @Autowired private Service service;
    @Autowired private TokenService tokenService;
    private ResponseEntity<?> message(int code,String text) { return ResponseEntity.status(code).body(Map.of("message",text)); }
    private boolean valid(String token,String role) { return tokenService.validateToken(token,role); }
    @Autowired private PatientService patientService;
    @Autowired private PatientRepository patients;
    @Autowired private DoctorRepository doctors;
    @GetMapping("/{token}")
    public ResponseEntity<?> getPatient(@PathVariable String token) {
        if(!valid(token,"patient")) return message(401,"Invalid token");
        return patientService.getPatientDetails(token);
    }
    @PostMapping
    public ResponseEntity<?> createPatient(@Valid @RequestBody Patient patient) {
        if(!service.validatePatient(patient)) return message(409,"Patient already exists");
        patient.setId(null); patientService.createPatient(patient); return message(201,"Patient created");
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login) { return service.validatePatientLogin(login); }
    @GetMapping("/{id}/{user}/{token}")
    public ResponseEntity<?> getPatientAppointment(@PathVariable Long id,@PathVariable String user,@PathVariable String token) {
        if(!valid(token,user)) return message(401,"Invalid token");
        if("patient".equals(user)&&Objects.equals(patients.findByEmail(tokenService.extractEmail(token)).getId(),id)) return patientService.getPatientAppointment(id);
        if("doctor".equals(user)) return patientService.getPatientAppointment(id,doctors.findByEmail(tokenService.extractEmail(token)).getId());
        return message(403,"Forbidden");
    }
    @GetMapping("/{id}/{token}")
    public ResponseEntity<?> getPatientAppointment(@PathVariable Long id,@PathVariable String token) {
        return getPatientAppointment(id,"patient",token);
    }
    @GetMapping("/filter/{condition}/{name}/{token}")
    public ResponseEntity<?> filterPatientAppointment(@PathVariable String condition,@PathVariable String name,@PathVariable String token) {
        if(!valid(token,"patient")) return message(401,"Invalid token");
        return service.filterPatient(condition,name,token);
    }
}
