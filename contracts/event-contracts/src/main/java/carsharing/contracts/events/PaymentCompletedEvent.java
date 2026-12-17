package carsharing.contracts.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentCompletedEvent(UUID eventId,
        Instant occurredAt,
        Long paymentId,
        Long rentalId,
        Long userId,
        BigDecimal amount,
        String currency) {
}
