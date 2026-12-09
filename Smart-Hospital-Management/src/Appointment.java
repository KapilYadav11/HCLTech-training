import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record Appointment(
        int id,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        double fee,
        AppointmentStatus status) {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("hh:mm a");

    // Compact constructor: validation
    public Appointment {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Patient and doctor are required");
        }
        if (date == null || time == null) {
            throw new IllegalArgumentException("Date and time are required");
        }
        if (status == null) {
            status = AppointmentStatus.BOOKED;
        }
    }

    // Records are immutable, so cancelling returns a NEW appointment with CANCELLED status
    public Appointment cancel() {
        return new Appointment(id, patient, doctor, date, time, fee, AppointmentStatus.CANCELLED);
    }

    public boolean isBooked() {
        return status == AppointmentStatus.BOOKED;
    }

    // Shortcut methods used later for reports
    public String patientName() {
        return patient.name();
    }

    public String doctorName() {
        return doctor.name();
    }

    // Formatted block for console display
    public String toDisplay() {
        return """
                Appointment ID  : %d
                Patient Name    : %s
                Doctor Name     : %s
                Appointment     : %s
                Time            : %s
                Consultation Fee: Rs.%.0f
                Status          : %s
                """.formatted(id, patient.name(), doctor.name(),
                date.format(DATE_FMT), time.format(TIME_FMT), fee, status);
    }
}