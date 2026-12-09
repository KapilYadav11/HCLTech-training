import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

// =====================================================================
//                              MAIN CLASS
// =====================================================================
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final DoctorService doctorService = new DoctorService();
    private static final AppointmentService appointmentService = new AppointmentService(doctorService);
    private static final ReportService reportService = new ReportService(appointmentService);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter Your Choice: ");

            running = switch (choice) {
                case 1 -> { displayDoctors(); yield true; }
                case 2 -> { searchDoctorBySpecialization(); yield true; }
                case 3 -> { searchPatientById(); yield true; }
                case 4 -> { bookAppointment(); yield true; }
                case 5 -> { displayAllAppointments(); yield true; }
                case 6 -> { searchAppointmentById(); yield true; }
                case 7 -> { cancelAppointment(); yield true; }
                case 8 -> { displayTodaysAppointments(); yield true; }
                case 9 -> {
                    System.out.println(reportService.generateHospitalReport());
                    System.out.println("Report Generated Successfully!");
                    yield true;
                }
                case 10 -> { reportService.generateAsyncReport(); yield true; }
                case 11 -> { System.out.println("Thank you. Goodbye!"); yield false; }
                default -> { System.out.println("Invalid choice. Please enter 1 to 11."); yield true; }
            };
        }
        scanner.close();
    }

    // ---------- Menu ----------

    private static void printMenu() {
        System.out.println("""

                =====================================
                HOSPITAL APPOINTMENT MANAGEMENT
                =====================================
                1. Display All Doctors
                2. Search Doctor By Specialization
                3. Search Patient By ID
                4. Book Appointment
                5. Display All Appointments
                6. Search Appointment By ID
                7. Cancel Appointment
                8. Display Today's Appointments
                9. Generate Hospital Report
                10. Generate Async Report
                11. Exit
                """);
    }

    // ---------- Module 1 ----------

    private static void displayDoctors() {
        System.out.println("""
                1. All doctors
                2. Doctors with fee above Rs.600
                3. Doctors sorted by fee
                """);
        int option = readInt("Choose: ");

        switch (option) {
            case 1 -> doctorService.displayAllDoctors();
            case 2 -> doctorService.displayDoctors(doctorService.doctorsWithFeeAbove600());
            case 3 -> doctorService.displayDoctors(doctorService.sortByFee());
            default -> System.out.println("Invalid option.");
        }
    }

    private static void searchDoctorBySpecialization() {
        String keyword = readLine("Enter Specialization: ");
        if (keyword.isBlank()) {
            System.out.println("Specialization cannot be empty.");
            return;
        }
        doctorService.displayDoctors(doctorService.searchBySpecialization(keyword));
    }

    private static void searchPatientById() {
        int id = readInt("Enter Patient ID: ");
        Optional<Patient> patient = doctorService.findPatientById(id);

        patient.ifPresentOrElse(
                p -> {
                    System.out.println(String.format("%-5s %-12s %-5s %s", "ID", "Name", "Age", "Phone"));
                    System.out.println("-".repeat(40));
                    System.out.println(p.toRow());
                },
                () -> System.out.println("Patient not found with ID: " + id));
    }

    // ---------- Module 2 ----------

    private static void bookAppointment() {
        System.out.println("========== BOOK APPOINTMENT ==========");
        int patientId = readInt("Enter Patient ID: ");
        int doctorId = readInt("Enter Doctor ID: ");

        Optional<LocalDate> date = AppointmentService.parseDate(readLine("Enter Date (yyyy-MM-dd): "));
        if (date.isEmpty()) {
            System.out.println("Invalid date. Use format 2026-12-10.");
            return;
        }

        Optional<LocalTime> time = AppointmentService.parseTime(readLine("Enter Time (HH:mm): "));
        if (time.isEmpty()) {
            System.out.println("Invalid time. Use 24-hour format like 10:30.");
            return;
        }

        BookingResult result = appointmentService.bookAppointment(
                patientId, doctorId, date.get(), time.get());

        // Pattern matching switch over the sealed interface
        switch (result) {
            case BookingResult.Success s -> {
                System.out.println("========== CONFIRMATION ==========");
                System.out.print(s.appointment().toDisplay());
                System.out.println("Appointment booked successfully!");
            }
            case BookingResult.Failure f -> System.out.println("Booking failed: " + f.reason());
        }
    }

    private static void displayAllAppointments() {
        printAppointments(appointmentService.getAllAppointments());
    }

    private static void searchAppointmentById() {
        int id = readInt("Enter Appointment ID: ");
        appointmentService.findById(id).ifPresentOrElse(
                a -> System.out.print(a.toDisplay()),
                () -> System.out.println("Appointment not found with ID: " + id));
    }

    private static void cancelAppointment() {
        int id = readInt("Enter Appointment ID to cancel: ");
        System.out.println(appointmentService.cancelAppointment(id));
    }

    private static void displayTodaysAppointments() {
        List<Appointment> today = appointmentService.getTodaysAppointments();
        if (today.isEmpty()) {
            System.out.println("No appointments scheduled for today (" + LocalDate.now() + ").");
            return;
        }
        printAppointments(today);
    }

    private static void printAppointments(List<Appointment> list) {
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        list.forEach(a -> {
            System.out.print(a.toDisplay());
            System.out.println("-".repeat(40));
        });
    }

    // ---------- Input helpers ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().strip();
    }

    private static int readInt(String prompt) {
        while (true) {
            String input = readLine(prompt);
            if (input.isBlank()) {
                System.out.println("Input cannot be empty.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

// =====================================================================
//                         RECORDS, ENUM, INTERFACE
// =====================================================================

record Doctor(int id, String name, String specialization, double fee) {

    Doctor {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Doctor name cannot be blank");
        }
        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException("Specialization cannot be blank");
        }
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
        name = name.strip();
        specialization = specialization.strip();
    }

    String toRow() {
        return String.format("%-5d %-12s %-16s Rs.%.0f", id, name, specialization, fee);
    }
}

record Patient(int id, String name, int age, String phone) {

    Patient {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient name cannot be blank");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        name = name.strip();
        phone = (phone == null) ? "" : phone.strip();
    }

    String toRow() {
        return String.format("%-5d %-12s %-5d %s", id, name, age, phone);
    }
}

enum AppointmentStatus {
    BOOKED,
    CANCELLED
}

record Appointment(
        int id,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        double fee,
        AppointmentStatus status) {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("hh:mm a");

    Appointment {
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

    // Records are immutable, so cancelling returns a NEW appointment
    Appointment cancel() {
        return new Appointment(id, patient, doctor, date, time, fee, AppointmentStatus.CANCELLED);
    }

    boolean isBooked() {
        return status == AppointmentStatus.BOOKED;
    }

    String toDisplay() {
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

sealed interface BookingResult permits BookingResult.Success, BookingResult.Failure {
    record Success(Appointment appointment) implements BookingResult { }
    record Failure(String reason) implements BookingResult { }
}

// =====================================================================
//                            PREDEFINED DATA
// =====================================================================

final class HospitalData {

    private HospitalData() { }

    static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit",  "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha",  "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul",  35, "9876543210"),
            202, new Patient(202, "Sneha",  28, "9876543211"),
            203, new Patient(203, "Vikram", 42, "9876543212"),
            204, new Patient(204, "Anjali", 31, "9876543213"),
            205, new Patient(205, "Rohan",  24, "9876543214")
    );
}

// =====================================================================
//                      MODULE 1: DOCTOR SERVICE
// =====================================================================

class DoctorService {

    private final Supplier<List<Doctor>> doctorSupplier = () -> HospitalData.DOCTORS;
    private final Predicate<Doctor> feeAbove600 = doctor -> doctor.fee() > 600;
    private final Function<Doctor, String> toRow = Doctor::toRow;
    private final Consumer<String> printer = System.out::println;

    void displayAllDoctors() {
        printHeader();
        doctorSupplier.get().stream()
                .map(toRow)
                .forEach(printer);
    }

    List<Doctor> searchBySpecialization(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }
        String key = keyword.strip().toLowerCase();
        return doctorSupplier.get().stream()
                .filter(d -> d.specialization().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    Optional<Doctor> findDoctorById(int id) {
        return doctorSupplier.get().stream()
                .filter(d -> d.id() == id)
                .findFirst();
    }

    Optional<Patient> findPatientById(int id) {
        return Optional.ofNullable(HospitalData.PATIENTS.get(id));
    }

    List<Doctor> doctorsWithFeeAbove600() {
        return doctorSupplier.get().stream()
                .filter(feeAbove600)
                .collect(Collectors.toList());
    }

    List<Doctor> sortByFee() {
        return doctorSupplier.get().stream()
                .sorted(Comparator.comparingDouble(Doctor::fee))
                .collect(Collectors.toList());
    }

    void displayDoctors(List<Doctor> doctors) {
        if (doctors.isEmpty()) {
            printer.accept("No doctors found.");
            return;
        }
        printHeader();
        doctors.stream().map(toRow).forEach(printer);
    }

    private void printHeader() {
        printer.accept(String.format("%-5s %-12s %-16s %s", "ID", "Name", "Specialization", "Fee"));
        printer.accept("-".repeat(46));
    }
}

// =====================================================================
//                     MODULE 2: APPOINTMENT SERVICE
// =====================================================================

class AppointmentService {

    private final DoctorService doctorService;
    private final List<Appointment> appointments = new ArrayList<>();
    private int nextId = 5001;

    AppointmentService(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    BookingResult bookAppointment(int patientId, int doctorId, LocalDate date, LocalTime time) {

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

        if (isSlotTaken(doctorId, date, time)) {
            return new BookingResult.Failure(doctor.get().name() + " is already booked on "
                    + date + " at " + time + ". Choose another time.");
        }

        Doctor d = doctor.get();
        Appointment appointment = new Appointment(
                nextId++, patient.get(), d, date, time, d.fee(), AppointmentStatus.BOOKED);

        appointments.add(appointment);
        return new BookingResult.Success(appointment);
    }

    private boolean isSlotTaken(int doctorId, LocalDate date, LocalTime time) {
        return appointments.stream()
                .anyMatch(a -> a.isBooked()
                        && a.doctor().id() == doctorId
                        && a.date().equals(date)
                        && a.time().equals(time));
    }

    Optional<Appointment> findById(int appointmentId) {
        return appointments.stream()
                .filter(a -> a.id() == appointmentId)
                .findFirst();
    }

    List<Appointment> getAllAppointments() {
        return List.copyOf(appointments);
    }

    String cancelAppointment(int appointmentId) {
        Optional<Appointment> found = findById(appointmentId);

        if (found.isEmpty()) {
            return "Appointment not found: " + appointmentId;
        }

        Appointment current = found.get();
        if (!current.isBooked()) {
            return "Appointment " + appointmentId + " is already cancelled.";
        }

        int index = appointments.indexOf(current);
        appointments.set(index, current.cancel());
        return "Appointment " + appointmentId + " cancelled successfully.";
    }

    List<Appointment> getTodaysAppointments() {
        LocalDate today = LocalDate.now();
        return appointments.stream()
                .filter(a -> a.date().equals(today))
                .toList();
    }

    static Optional<LocalDate> parseDate(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(LocalDate.parse(input.strip()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    static Optional<LocalTime> parseTime(String input) {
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
    static String statusLabel(AppointmentStatus status) {
        return switch (status) {
            case BOOKED -> "Confirmed";
            case CANCELLED -> "Cancelled by staff";
        };
    }
}

// =====================================================================
//                  MODULE 3: REPORT SERVICE (ASYNC)
// =====================================================================

class ReportService {

    private final AppointmentService appointmentService;

    ReportService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    record Stats(long total, long booked, long cancelled) { }

    Stats calculateStats(List<Appointment> list) {
        long total = list.size();
        long booked = list.stream().filter(Appointment::isBooked).count();
        return new Stats(total, booked, total - booked);
    }

    double calculateRevenue(List<Appointment> list) {
        return list.stream()
                .filter(Appointment::isBooked)
                .mapToDouble(Appointment::fee)
                .sum();
    }

    Map<String, Long> groupByDoctor(List<Appointment> list) {
        Map<Doctor, Long> counts = list.stream()
                .collect(Collectors.groupingBy(Appointment::doctor, Collectors.counting()));

        return counts.entrySet().stream()
                .sorted(Comparator.comparingInt(e -> e.getKey().id()))
                .collect(Collectors.toMap(
                        e -> e.getKey().name(),
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
    }

    Optional<Map.Entry<String, Long>> topDoctor(List<Appointment> list) {
        return groupByDoctor(list).entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }

    String generateHospitalReport() {
        var list = appointmentService.getAllAppointments();
        var stats = calculateStats(list);
        var revenue = calculateRevenue(list);
        return buildReport(stats, revenue, list);
    }

    private String buildReport(Stats stats, double revenue, List<Appointment> list) {
        var doctorWise = groupByDoctor(list).entrySet().stream()
                .map(e -> String.format("%-10s: %d", e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n"));

        var top = topDoctor(list)
                .map(e -> e.getKey() + " (" + e.getValue() + " appointments)")
                .orElse("N/A");

        if (doctorWise.isEmpty()) {
            doctorWise = "No appointments yet.";
        }

        return """
                ========== HOSPITAL REPORT ==========
                Total Appointments  : %d
                Booked Appointments : %d
                Cancelled           : %d
                Total Revenue       : Rs.%.0f
                Busiest Doctor      : %s

                Doctor Wise Appointments:
                %s
                """.formatted(stats.total(), stats.booked(), stats.cancelled(),
                revenue, top, doctorWise);
    }

    void generateAsyncReport() {
        var snapshot = appointmentService.getAllAppointments();

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            Callable<Stats> statsTask = () -> {
                System.out.println("[Task 1] Calculating statistics on " + Thread.currentThread().getName());
                return calculateStats(snapshot);
            };

            Callable<Double> revenueTask = () -> {
                System.out.println("[Task 2] Calculating revenue on " + Thread.currentThread().getName());
                return calculateRevenue(snapshot);
            };

            Future<Stats> statsFuture = executor.submit(statsTask);
            Future<Double> revenueFuture = executor.submit(revenueTask);

            CompletableFuture.supplyAsync(() -> {
                        try {
                            return buildReport(statsFuture.get(), revenueFuture.get(), snapshot);
                        } catch (InterruptedException | ExecutionException e) {
                            throw new RuntimeException("Report generation failed", e);
                        }
                    }, executor)
                    .thenApply(report -> report + "Async Report Generated Successfully!")
                    .thenAccept(System.out::println)
                    .exceptionally(ex -> {
                        System.out.println("Async report failed: " + ex.getMessage());
                        return null;
                    })
                    .join();
        } finally {
            executor.shutdown();
        }
    }
}