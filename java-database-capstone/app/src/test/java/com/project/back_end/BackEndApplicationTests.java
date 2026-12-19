package com.project.back_end;

import com.project.back_end.models.Appointment;
import com.project.back_end.services.Passwords;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BackEndApplicationTests {
    @Test
    void appointmentDerivesOneHourEndTime() {
        Appointment appointment = new Appointment();
        appointment.setAppointmentTime(LocalDateTime.of(2030, 1, 1, 9, 0));
        assertEquals(appointment.getAppointmentTime().plusHours(1), appointment.getEndTime());
        assertEquals(appointment.getAppointmentTime().toLocalDate(), appointment.getAppointmentDate());
    }

    @Test
    void passwordHashesAreSaltedAndVerified() {
        String first = Passwords.hash("demoPassword");
        String second = Passwords.hash("demoPassword");
        assertNotEquals(first, second);
        assertTrue(Passwords.matches("demoPassword", first));
        assertFalse(Passwords.matches("wrong", first));
    }
}
