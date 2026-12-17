package carsharing.contracts.events;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record RentalOverdueEvent(UUID eventId,
        Instant occurredAt,
        Long rentalId,
        Long userId,
        Long carId,
        LocalDate returnDate,
        LocalDate detectedAt) {
}
