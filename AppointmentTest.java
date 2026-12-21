package appointmentservice;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Test;

public class AppointmentTest {

    @Test
    public void testValidAppointment() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        Appointment appointment =
                new Appointment("A123", futureDate, "Doctor Appointment");

        assertEquals("A123", appointment.getAppointmentId());
        assertEquals(futureDate, appointment.getAppointmentDate());
        assertEquals("Doctor Appointment", appointment.getDescription());
    }

    @Test
    public void testNullAppointmentId() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(null, futureDate, "Test");
        });
    }

    @Test
    public void testAppointmentIdTooLong() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345678901", futureDate, "Test");
        });
    }

    @Test
    public void testNullDate() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("A001", null, "Test");
        });
    }

    @Test
    public void testPastDate() {

        Date pastDate = new Date(System.currentTimeMillis() - 86400000);

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("A001", pastDate, "Test");
        });
    }

    @Test
    public void testNullDescription() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("A001", futureDate, null);
        });
    }

    @Test
    public void testDescriptionTooLong() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        String longDescription =
                "This description is definitely longer than fifty characters long.";

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("A001", futureDate, longDescription);
        });
    }

    @Test
    public void testUpdateDate() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Date newDate = new Date(System.currentTimeMillis() + 172800000);

        Appointment appointment =
                new Appointment("A001", futureDate, "Meeting");

        appointment.setAppointmentDate(newDate);

        assertEquals(newDate, appointment.getAppointmentDate());
    }

    @Test
    public void testUpdateDescription() {

        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        Appointment appointment =
                new Appointment("A001", futureDate, "Initial Description");

        appointment.setDescription("Updated Description");

        assertEquals("Updated Description",
                appointment.getDescription());
    }
}