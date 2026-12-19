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
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired private Service service;
    @Autowired private TokenService tokenService;
    private ResponseEntity<?> message(int code,String text) { return ResponseEntity.status(code).body(Map.of("message",text)); }
    private boolean valid(String token,String role) { return tokenService.validateToken(token,role); }
    @Autowired private AppointmentService appointmentService;
    @GetMapping("/{date}/{patientName}/{token}")
    public ResponseEntity<?> getAppointments(@PathVariable String date,@PathVariable String patientName,@PathVariable String token) {
        if(!valid(token,"doctor")) return message(401,"Invalid token");
        return ResponseEntity.ok(Map.of("appointments",appointmentService.getAppointments(date,patientName,token)));
    }
    @PostMapping("/{token}")
    public ResponseEntity<?> bookAppointment(@Valid @RequestBody Appointment appointment,@PathVariable String token) {
        if(!valid(token,"patient")) return message(401,"Invalid token");
        return switch(appointmentService.bookAppointment(appointment,token)) {
            case 1 -> message(201,"Appointment booked successfully");
            case -1 -> message(404,"Doctor not found");
            case -2 -> message(403,"Forbidden");
            default -> message(409,"Appointment slot unavailable");
        };
    }
    @PutMapping("/{token}")
    public ResponseEntity<?> updateAppointment(@Valid @RequestBody Appointment appointment,@PathVariable String token) {
        if(!valid(token,"patient")) return message(401,"Invalid token");
        return appointmentService.updateAppointment(appointment,token);
    }
    @DeleteMapping("/{id}/{token}")
    public ResponseEntity<?> cancelAppointment(@PathVariable Long id,@PathVariable String token) {
        if(!valid(token,"patient")) return message(401,"Invalid token");
        return appointmentService.cancelAppointment(id,token);
    }
}
