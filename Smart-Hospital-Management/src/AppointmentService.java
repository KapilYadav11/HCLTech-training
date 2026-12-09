import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentService {

    private final DoctorService doctorService;

    // Appointments are stored here (records are immutable, so we replace them on cancel)
    private final List<Appointment> appointments = new ArrayList<>();

    // First appointment ID will be 5001 (matches the sample output)
    private int nextId = 5001;

    public AppointmentService(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // 1. Book an appointment using Patient ID and Doctor ID
    public BookingResult bookAppointment(int patientId, int doctorId, LocalDate date, LocalTime time) {

        Optional<Patient> patient = doctorService.findPatientById(patientId);
        if (patient.isEmpty()) {
            return new BookingResult.Failure("Invalid Patient ID: " + patientId);
        }

        Optional<Doctor> doctor = doctorService.findDoctorById(doctorId);
        if (doctor.isEmpty()) {
            return new BookingResult.Failure("Invalid Doctor ID: " + doctorId);
        }

        if (date.isBefore(LocalDate.now())) {
            return new BookingResult.Failure("Cannot book an appointment in the past.");
        }

        // Prevent duplicate booking: same doctor, same date, same time, still BOOKED
        if (isSlotTaken(doctorId, date, time)) {
            return new BookingResult.Failure(
                    "Dr. slot already booked on " + date + " at " + time + ". Choose another time.");
        }

        Doctor d = doctor.get();
        // Fee is calculated automatically from the doctor's consultation fee
        Appointment appointment = new Appointment(
                nextId++, patient.get(), d, date, time, d.fee(), AppointmentStatus.BOOKED);

        appointments.add(appointment);
        return new BookingResult.Success(appointment);
    }

    // Duplicate check (cancelled appointments free up the slot)
    private boolean isSlotTaken(int doctorId, LocalDate date, LocalTime time) {
        return appointments.stream()
                .anyMatch(a -> a.isBooked()
                        && a.doctor().id() == doctorId
                        && a.date().equals(date)
                        && a.time().equals(time));
    }

    // 2. Search appointment by ID
    public Optional<Appointment> findById(int appointmentId) {
        return appointments.stream()
                .filter(a -> a.id() == appointmentId)
                .findFirst();
    }

    // 3. Get all appointments (copy, so outside code cannot modify our list)
    public List<Appointment> getAllAppointments() {
        return List.copyOf(appointments);
    }

    // 4. Cancel an appointment
    public String cancelAppointment(int appointmentId) {
        Optional<Appointment> found = findById(appointmentId);

        if (found.isEmpty()) {
            return "Appointment not found: " + appointmentId;
        }

        Appointment current = found.get();
        if (!current.isBooked()) {
            return "Appointment " + appointmentId + " is already cancelled.";
        }

        // Replace the old record with the cancelled copy
        int index = appointments.indexOf(current);
        appointments.set(index, current.cancel());
        return "Appointment " + appointmentId + " cancelled successfully.";
    }

    // 5. Appointments scheduled for today
    public List<Appointment> getTodaysAppointments() {
        LocalDate today = LocalDate.now();
        return appointments.stream()
                .filter(a -> a.date().equals(today))
                .toList();
    }

    // Parsing helpers used by Main (strip() and isBlank() on user input)
    public static Optional<LocalDate> parseDate(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(LocalDate.parse(input.strip()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public static Optional<LocalTime> parseTime(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(LocalTime.parse(input.strip()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    // Switch expression: friendly label for each status
    public static String statusLabel(AppointmentStatus status) {
        return switch (status) {
            case BOOKED -> "Confirmed";
            case CANCELLED -> "Cancelled by staff";
        };
    }
}