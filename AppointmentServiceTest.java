package appointmentservice;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Test;

public class AppointmentServiceTest {

    @Test
    public void testAddAppointment() {

        AppointmentService service = new AppointmentService();

        Appointment appointment =
                new Appointment(
                        "A001",
                        new Date(System.currentTimeMillis() + 86400000),
                        "Team Meeting");

        service.addAppointment(appointment);

        assertNotNull(service.getAppointment("A001"));
    }

    @Test
    public void testDuplicateAppointmentId() {

        AppointmentService service = new AppointmentService();

        Appointment appointment1 =
                new Appointment(
                        "A001",
                        new Date(System.currentTimeMillis() + 86400000),
                        "Meeting");

        Appointment appointment2 =
                new Appointment(
                        "A001",
                        new Date(System.currentTimeMillis() + 172800000),
                        "Doctor Visit");

        service.addAppointment(appointment1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(appointment2);
        });
    }

    @Test
    public void testDeleteAppointment() {

        AppointmentService service = new AppointmentService();

        Appointment appointment =
                new Appointment(
                        "A002",
                        new Date(System.currentTimeMillis() + 86400000),
                        "Interview");

        service.addAppointment(appointment);

        service.deleteAppointment("A002");

        assertNull(service.getAppointment("A002"));
    }

    @Test
    public void testDeleteNonexistentAppointment() {

        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("BADID");
        });
    }
}
