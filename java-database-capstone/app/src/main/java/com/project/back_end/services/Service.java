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
public class Service {
    @Autowired private TokenService tokenService;
    @Autowired private AdminRepository adminRepository;
    @Autowired private DoctorRepository doctorRepository;
    @Autowired private PatientRepository patientRepository;
    @Autowired private DoctorService doctorService;
    @Autowired private PatientService patientService;
    public ResponseEntity<Map<String,String>> validateToken(String token,String user) {
        return tokenService.validateToken(token,user)?ResponseEntity.ok(Map.of()):ResponseEntity.status(401).body(Map.of("message","Invalid or expired token"));
    }
    public ResponseEntity<?> validateAdmin(Admin admin) {
        Admin saved=adminRepository.findByUsername(admin.getUsername());
        if(saved==null||!Passwords.matches(admin.getPassword(),saved.getPassword())) return ResponseEntity.status(401).body(Map.of("message","Invalid credentials"));
        return ResponseEntity.ok(Map.of("token",tokenService.generateToken(saved.getUsername(),"admin")));
    }
    public static boolean absent(String value) { return value==null||value.isBlank()||value.equalsIgnoreCase("null")||value.equalsIgnoreCase("all"); }
    public List<Doctor> filterDoctor(String name,String time,String specialty) {
        List<Doctor> doctors=doctorService.getDoctors();
        if(!absent(name)) doctors=doctors.stream().filter(d->d.getName().toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))).toList();
        if(!absent(specialty)) doctors=doctors.stream().filter(d->d.getSpecialty().equalsIgnoreCase(specialty)).toList();
        if(!absent(time)) doctors=doctorService.filterDoctorByTime(doctors,time);
        return doctors;
    }
    public int validateAppointment(Appointment appointment) {
        if(appointment.getDoctor()==null||appointment.getDoctor().getId()==null||!doctorRepository.existsById(appointment.getDoctor().getId())) return -1;
        if(appointment.getAppointmentTime()==null||!appointment.getAppointmentTime().isAfter(LocalDateTime.now())) return 0;
        var t=appointment.getAppointmentTime();
        return doctorService.getDoctorAvailability(appointment.getDoctor().getId(),t.toLocalDate()).contains(t.toLocalTime().toString().substring(0,5)+"-"+t.plusHours(1).toLocalTime().toString().substring(0,5))?1:0;
    }
    public boolean validatePatient(Patient patient) { return patientRepository.findByEmailOrPhone(patient.getEmail(),patient.getPhone())==null; }
    public ResponseEntity<?> validatePatientLogin(Login login) {
        Patient p=patientRepository.findByEmail(login.getEmail());
        if(p==null||!Passwords.matches(login.getPassword(),p.getPassword())) return ResponseEntity.status(401).body(Map.of("message","Invalid credentials"));
        return ResponseEntity.ok(Map.of("token",tokenService.generateToken(p.getEmail(),"patient")));
    }
    public ResponseEntity<?> filterPatient(String condition,String name,String token) {
        Long id=patientRepository.findByEmail(tokenService.extractEmail(token)).getId();
        return absent(name)?patientService.filterByCondition(id,condition):patientService.filterByDoctorAndCondition(id,name,condition);
    }
}
