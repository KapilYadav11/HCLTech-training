import java.util.List;
import java.util.Map;

public final class HospitalData {

    // Private constructor: this is a utility class, no objects needed
    private HospitalData() { }

    // Predefined doctors (immutable list)
    public static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit",  "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha",  "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Predefined patients (immutable map: Patient ID -> Patient)
    public static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul",  35, "9876543210"),
            202, new Patient(202, "Sneha",  28, "9876543211"),
            203, new Patient(203, "Vikram", 42, "9876543212"),
            204, new Patient(204, "Anjali", 31, "9876543213"),
            205, new Patient(205, "Rohan",  24, "9876543214")
    );
}