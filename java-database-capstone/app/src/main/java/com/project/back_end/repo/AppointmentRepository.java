package com.project.back_end.repo;
import com.project.back_end.models.Appointment;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.*;
import jakarta.persistence.LockModeType;
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorIdAndAppointmentTimeBetween(Long doctorId, LocalDateTime start, LocalDateTime end);
    List<Appointment> findByDoctorIdAndPatientNameContainingIgnoreCaseAndAppointmentTimeBetween(Long doctorId, String patientName, LocalDateTime start, LocalDateTime end);
    List<Appointment> findByDoctorIdOrderByAppointmentTimeAsc(Long doctorId);
    @Modifying @Transactional
    void deleteByDoctorId(Long doctorId);
    List<Appointment> findByPatientId(Long patientId);
    List<Appointment> findByPatientIdAndStatusOrderByAppointmentTimeAsc(Long patientId, int status);
    List<Appointment> findByDoctorNameContainingIgnoreCaseAndPatientId(String doctorName, Long patientId);
    List<Appointment> findByDoctorNameContainingIgnoreCaseAndPatientIdAndStatus(String doctorName, Long patientId, int status);
    @Modifying @Transactional
    @Query("update Appointment a set a.status = :status where a.id = :id")
    void updateStatus(@org.springframework.data.repository.query.Param("status") int status, @org.springframework.data.repository.query.Param("id") long id);
}
