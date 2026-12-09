public record Doctor(int id, String name, String specialization, double fee) {

    public Doctor {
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

    public String toRow() {
        return String.format("%-5d %-12s %-16s Rs.%.0f", id, name, specialization, fee);
    }
}