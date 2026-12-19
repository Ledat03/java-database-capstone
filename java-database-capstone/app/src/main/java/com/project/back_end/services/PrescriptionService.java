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
public class PrescriptionService {
    @Autowired private PrescriptionRepository prescriptionRepository;
    public ResponseEntity<?> savePrescription(Prescription prescription) {
        if(!prescriptionRepository.findByAppointmentId(prescription.getAppointmentId()).isEmpty()) return ResponseEntity.badRequest().body(Map.of("message","Prescription already exists"));
        prescription.setId(null); prescriptionRepository.save(prescription); return ResponseEntity.status(201).body(Map.of("message","Prescription saved"));
    }
    public ResponseEntity<?> getPrescription(Long id) { return ResponseEntity.ok(Map.of("prescription",prescriptionRepository.findByAppointmentId(id))); }

}
