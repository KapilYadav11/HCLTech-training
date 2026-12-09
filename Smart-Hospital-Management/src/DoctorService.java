import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class DoctorService {

    // Supplier: provides the list of doctors (no input, returns a value)
    private final Supplier<List<Doctor>> doctorSupplier = () -> HospitalData.DOCTORS;

    // Predicate: test whether a doctor's fee is above Rs.600
    private final Predicate<Doctor> feeAbove600 = doctor -> doctor.fee() > 600;

    // Function: convert a Doctor into a display row
    private final Function<Doctor, String> toRow = Doctor::toRow;

    // Consumer: print any string to the console
    private final Consumer<String> printer = System.out::println;

    // 1. Display all doctors
    public void displayAllDoctors() {
        printHeader();
        doctorSupplier.get().stream()
                .map(toRow)
                .forEach(printer);
    }

    // 2. Search doctors by specialization (partial, case-insensitive)
    public List<Doctor> searchBySpecialization(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }
        String key = keyword.strip().toLowerCase();
        return doctorSupplier.get().stream()
                .filter(d -> d.specialization().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    // 3. Find a doctor by ID (Optional handles an invalid ID)
    public Optional<Doctor> findDoctorById(int id) {
        return doctorSupplier.get().stream()
                .filter(d -> d.id() == id)
                .findFirst();
    }

    // 4. Find a patient by ID (Optional handles an invalid ID)
    public Optional<Patient> findPatientById(int id) {
        return Optional.ofNullable(HospitalData.PATIENTS.get(id));
    }

    // 5. Filter doctors with fee above Rs.600
    public List<Doctor> doctorsWithFeeAbove600() {
        return doctorSupplier.get().stream()
                .filter(feeAbove600)
                .collect(Collectors.toList());
    }

    // 6. Sort doctors by consultation fee (ascending)
    public List<Doctor> sortByFee() {
        return doctorSupplier.get().stream()
                .sorted(Comparator.comparingDouble(Doctor::fee))
                .collect(Collectors.toList());
    }

    // Helper: print a list of doctors using the Consumer and Function
    public void displayDoctors(List<Doctor> doctors) {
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