public sealed interface BookingResult
        permits BookingResult.Success, BookingResult.Failure {

    // Booking worked: carries the created appointment
    record Success(Appointment appointment) implements BookingResult { }

    // Booking failed: carries the reason
    record Failure(String reason) implements BookingResult { }
}