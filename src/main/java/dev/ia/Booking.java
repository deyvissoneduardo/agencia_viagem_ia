package dev.ia;

import java.time.LocalDate;

public record Booking(
        Long id,
        String custumerName,
        String destination,
        LocalDate startDate,
        LocalDate endDate,
        BookingStatus status,
        Category category
) {
}
