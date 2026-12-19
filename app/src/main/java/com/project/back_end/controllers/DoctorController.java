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
@RequestMapping("${api.path}doctor")
public class DoctorController {
    @Autowired private Service service;
    @Autowired private TokenService tokenService;
    private ResponseEntity<?> message(int code,String text) { return ResponseEntity.status(code).body(Map.of("message",text)); }
    private boolean valid(String token,String role) { return tokenService.validateToken(token,role); }
    @Autowired private DoctorService doctorService;
    @Autowired private DoctorRepository doctors;
    @GetMapping("/availability/{user}/{doctorId}/{date}/{token}")
    public ResponseEntity<?> getDoctorAvailability(@PathVariable String user,@PathVariable Long doctorId,@PathVariable String date,@PathVariable String token) {
        if(!valid(token,user)) return message(401,"Invalid token");
        if(!doctors.existsById(doctorId)) return message(404,"Doctor not found");
        return ResponseEntity.ok(Map.of("availability",doctorService.getDoctorAvailability(doctorId,LocalDate.parse(date))));
    }
    @GetMapping
    public ResponseEntity<?> getDoctor() { return ResponseEntity.ok(Map.of("doctors",doctorService.getDoctors())); }
    @PostMapping("/{token}")
    public ResponseEntity<?> saveDoctor(@Valid @RequestBody Doctor doctor,@PathVariable String token) {
        if(!valid(token,"admin")) return message(401,"Invalid admin token");
        doctor.setId(null);
        return doctorService.saveDoctor(doctor)==1?message(201,"Doctor added to db"):message(409,"Doctor already exists");
    }
    @PostMapping("/login")
    public ResponseEntity<?> doctorLogin(@RequestBody Login login) { return doctorService.validateDoctor(login); }
    @PutMapping("/{token}")
    public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor,@PathVariable String token) {
        if(!valid(token,"admin")&&(!valid(token,"doctor")||!Objects.equals(doctors.findByEmail(tokenService.extractEmail(token)).getId(),doctor.getId()))) return message(403,"Not authorized");
        return doctorService.updateDoctor(doctor)==1?message(200,"Doctor updated"):message(404,"Doctor not found");
    }
    @DeleteMapping("/{id}/{token}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id,@PathVariable String token) {
        if(!valid(token,"admin")) return message(401,"Invalid admin token");
        return doctorService.deleteDoctor(id)==1?message(200,"Doctor deleted successfully"):message(404,"Doctor not found with id");
    }
    @GetMapping("/filter/{name}/{time}/{speciality}")
    public ResponseEntity<?> filter(@PathVariable String name,@PathVariable String time,@PathVariable String speciality) {
        return ResponseEntity.ok(Map.of("doctors",service.filterDoctor(name,time,speciality)));
    }
}
