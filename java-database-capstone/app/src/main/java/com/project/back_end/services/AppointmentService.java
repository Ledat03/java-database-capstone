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
public class AppointmentService {
    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private DoctorRepository doctorRepository;
    @Autowired private PatientRepository patientRepository;
    @Autowired private TokenService tokenService;
    @Autowired private DoctorService doctorService;
    private Long patientId(String token) { return patientRepository.findByEmail(tokenService.extractEmail(token)).getId(); }
    private boolean available(Doctor d, LocalDateTime time, Long exclude) {
        if(time==null||!time.isAfter(LocalDateTime.now())||time.getMinute()!=0||time.getSecond()!=0) return false;
        String slot=time.toLocalTime().toString().substring(0,5)+"-"+time.plusHours(1).toLocalTime().toString().substring(0,5);
        if(!d.getAvailableTimes().contains(slot)) return false;
        return appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(d.getId(),time.minusHours(1).plusNanos(1),time.plusHours(1).minusNanos(1)).stream()
            .noneMatch(a->a.getStatus()!=2&&!Objects.equals(a.getId(),exclude));
    }
    @Transactional(isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED)
    public int bookAppointment(Appointment a,String token) {
        if(a.getPatient()==null||!patientId(token).equals(a.getPatient().getId())) return -2;
        if(a.getDoctor()==null||a.getDoctor().getId()==null) return -1;
        Doctor d=doctorRepository.lockById(a.getDoctor().getId()).orElse(null);
        if(d==null) return -1;
        if(!available(d,a.getAppointmentTime(),null)) return 0;
        a.setId(null); a.setDoctor(d); a.setPatient(patientRepository.findById(patientId(token)).orElseThrow()); a.setStatus(0);
        appointmentRepository.save(a); return 1;
    }
    @Transactional(isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED)
    public ResponseEntity<?> updateAppointment(Appointment request,String token) {
        Appointment a=appointmentRepository.findById(request.getId()).orElse(null);
        if(a==null) return ResponseEntity.notFound().build();
        if(!a.getPatient().getId().equals(patientId(token))) return ResponseEntity.status(403).body(Map.of("message","Forbidden"));
        Doctor d=doctorRepository.lockById(a.getDoctor().getId()).orElseThrow();
        if(!available(d,request.getAppointmentTime(),a.getId())) return ResponseEntity.status(409).body(Map.of("message","Appointment slot unavailable"));
        a.setAppointmentTime(request.getAppointmentTime()); appointmentRepository.save(a);
        return ResponseEntity.ok(Map.of("message","Appointment updated"));
    }
    @Transactional
    public ResponseEntity<?> cancelAppointment(Long id,String token) {
        Appointment a=appointmentRepository.findById(id).orElse(null);
        if(a==null) return ResponseEntity.notFound().build();
        if(!a.getPatient().getId().equals(patientId(token))) return ResponseEntity.status(403).body(Map.of("message","Forbidden"));
        appointmentRepository.delete(a); return ResponseEntity.ok(Map.of("message","Appointment cancelled"));
    }
    @Transactional(readOnly=true)
    public List<Appointment> getAppointments(String date,String patientName,String token) {
        Long id=doctorRepository.findByEmail(tokenService.extractEmail(token)).getId();
        List<Appointment> list=appointmentRepository.findByDoctorIdOrderByAppointmentTimeAsc(id);
        return list.stream().filter(a->Service.absent(date)||a.getAppointmentDate().toString().equals(date))
            .filter(a->Service.absent(patientName)||a.getPatient().getName().toLowerCase(Locale.ROOT).contains(patientName.toLowerCase(Locale.ROOT))).toList();
    }
    @Transactional
    public void changeStatus(int status,long id) { appointmentRepository.updateStatus(status,id); }

}
