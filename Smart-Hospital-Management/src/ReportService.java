import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class ReportService {

    private final AppointmentService appointmentService;

    public ReportService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Small record to carry the counts together
    public record Stats(long total, long booked, long cancelled) { }

    // 1, 2. Total, booked and cancelled counts
    public Stats calculateStats(List<Appointment> list) {
        long total = list.size();
        long booked = list.stream().filter(Appointment::isBooked).count();
        return new Stats(total, booked, total - booked);
    }

    // 3. Total revenue from BOOKED appointments only
    public double calculateRevenue(List<Appointment> list) {
        return list.stream()
                .filter(Appointment::isBooked)
                .mapToDouble(Appointment::fee)
                .sum();
    }

    // 5. Group appointments by doctor (count per doctor), in doctor ID order
    public Map<String, Long> groupByDoctor(List<Appointment> list) {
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

    // 4. Doctor with the highest number of appointments
    public Optional<Map.Entry<String, Long>> topDoctor(List<Appointment> list) {
        return groupByDoctor(list).entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }

    // Menu option 9: synchronous hospital report
    public String generateHospitalReport() {
        var list = appointmentService.getAllAppointments();
        var stats = calculateStats(list);
        var revenue = calculateRevenue(list);
        return buildReport(stats, revenue, list);
    }

    // Builds the report text (Text Block + formatted())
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

    // Menu option 10: asynchronous report
    public void generateAsyncReport() {
        // Take a snapshot so both tasks read the same data safely
        var snapshot = appointmentService.getAllAppointments();

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            // Task 1 (Callable): appointment statistics
            Callable<Stats> statsTask = () -> {
                System.out.println("[Task 1] Calculating statistics on " + Thread.currentThread().getName());
                return calculateStats(snapshot);
            };

            // Task 2 (Callable): total revenue
            Callable<Double> revenueTask = () -> {
                System.out.println("[Task 2] Calculating revenue on " + Thread.currentThread().getName());
                return calculateRevenue(snapshot);
            };

            // Both tasks start running in parallel
            Future<Stats> statsFuture = executor.submit(statsTask);
            Future<Double> revenueFuture = executor.submit(revenueTask);

            // CompletableFuture chain: combine results -> build report -> print it
            CompletableFuture.supplyAsync(() -> {
                        try {
                            // Future.get() waits for each task to finish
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
                    .join();   // wait here so the menu does not continue before the report prints
        } finally {
            executor.shutdown();
        }
    }
}