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
public class DoctorService {
    @Autowired private DoctorRepository doctorRepository;
    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private TokenService tokenService;
    @Transactional(readOnly=true)
    public List<String> getDoctorAvailability(Long doctorId, LocalDate date) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        var booked = appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(doctorId, date.atStartOfDay(), date.atTime(23,59,59));
        return doctor.getAvailableTimes().stream().filter(slot -> booked.stream().noneMatch(a ->
            a.getStatus()!=2 && slot.startsWith(a.getAppointmentTime().toLocalTime().toString().substring(0,5)))).toList();
    }
    @Transactional
    public int saveDoctor(Doctor doctor) {
        if (doctorRepository.findByEmail(doctor.getEmail()) != null) return -1;
        doctor.setPassword(Passwords.hash(doctor.getPassword()));
        doctorRepository.save(doctor); return 1;
    }
    @Transactional
    public int updateDoctor(Doctor doctor) {
        var old = doctorRepository.findById(doctor.getId());
        if (old.isEmpty()) return -1;
        Doctor d = old.get();
        d.setName(doctor.getName()); d.setEmail(doctor.getEmail()); d.setSpecialty(doctor.getSpecialty());
        d.setPhone(doctor.getPhone()); d.setAvailableTimes(doctor.getAvailableTimes());
        if (doctor.getPassword()!=null && !doctor.getPassword().isBlank()) d.setPassword(Passwords.hash(doctor.getPassword()));
        doctorRepository.save(d); return 1;
    }
    @Transactional(readOnly=true)
    public List<Doctor> getDoctors() { return doctorRepository.findAll(); }
    @Transactional
    public int deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) return -1;
        appointmentRepository.deleteByDoctorId(id); doctorRepository.deleteById(id); return 1;
    }
    public ResponseEntity<?> validateDoctor(Login login) {
        Doctor doctor = doctorRepository.findByEmail(login.getEmail());
        if (doctor == null || !Passwords.matches(login.getPassword(), doctor.getPassword())) return ResponseEntity.status(401).body(Map.of("message","Invalid credentials"));
        return ResponseEntity.ok(Map.of("token",tokenService.generateToken(doctor.getEmail(),"doctor")));
    }
    @Transactional(readOnly=true)
    public List<Doctor> findDoctorByName(String name) { return getDoctors().stream().filter(d -> d.getName().toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))).toList(); }
    public List<Doctor> filterDoctorByTime(List<Doctor> doctors, String time) {
        return doctors.stream().filter(d -> d.getAvailableTimes().stream().anyMatch(slot -> {
            if ("AM".equalsIgnoreCase(time)) return LocalTime.parse(slot.split("-")[0]).getHour()<12;
            if ("PM".equalsIgnoreCase(time)) return LocalTime.parse(slot.split("-")[0]).getHour()>=12;
            return slot.equalsIgnoreCase(time);
        })).toList();
    }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorsByNameSpecilityandTime(String name,String specialty,String time) {
        return filterDoctorByTime(doctorRepository.findByNameContainingIgnoreCaseAndSpecialtyIgnoreCase(name,specialty),time);
    }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorByNameAndTime(String name,String time) { return filterDoctorByTime(findDoctorByName(name),time); }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorByNameAndSpecility(String name,String specialty) { return doctorRepository.findByNameContainingIgnoreCaseAndSpecialtyIgnoreCase(name,specialty); }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorByTimeAndSpecility(String time,String specialty) { return filterDoctorByTime(filterDoctorBySpecility(specialty),time); }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorBySpecility(String specialty) { return doctorRepository.findBySpecialtyIgnoreCase(specialty); }
    @Transactional(readOnly=true)
    public List<Doctor> filterDoctorsByTime(String time) { return filterDoctorByTime(getDoctors(),time); }

}
