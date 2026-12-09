public record Patient(int id, String name, int age, String phone) {

    // Compact constructor: validation runs every time a Patient is created
    public Patient {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient name cannot be blank");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        name = name.strip();
        phone = (phone == null) ? "" : phone.strip();
    }

    // Formatted row for console display
    public String toRow() {
        return String.format("%-5d %-12s %-5d %s", id, name, age, phone);
    }
}