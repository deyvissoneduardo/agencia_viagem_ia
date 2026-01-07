package dev.ia;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class BookingService {

    private final Map<Long, Booking> bookings = new HashMap<>();

    public BookingService() {
        bookings.put(123L, new Booking(123L, "Khetlen Lopes", "Brasilia",
                LocalDate.now().plusMonths(2).plusDays(20),
                LocalDate.now().plusMonths(2),
                BookingStatus.CONFIRMED,
                Category.ADVENTURE
        ));
        bookings.put(321L, new Booking(321L, "Brenda Patino", "Goiais",
                LocalDate.now().plusMonths(2).plusDays(20),
                LocalDate.now().plusMonths(2),
                BookingStatus.CONFIRMED,
                Category.ADVENTURE
        ));
        bookings.put(456L, new Booking(456L, "Barbara Carvalho", "Rio",
                LocalDate.now().plusMonths(3).plusDays(30),
                LocalDate.now().plusMonths(3),
                BookingStatus.CANCELLED,
                Category.TREASURES
        ));
        bookings.put(654L, new Booking(654L, "Geane Barreto", "Minas",
                LocalDate.now().plusMonths(3).plusDays(30),
                LocalDate.now().plusMonths(3),
                BookingStatus.CANCELLED,
                Category.TREASURES
        ));
    }

    public Optional<Booking> getBookgingDetail(long bookingiD) {
        return Optional.ofNullable(bookings.get(bookingiD));
    }

    public Optional<Booking> cancelBooking(long bookingID) {
        String currentUser = SecurityContext.getCurrentUser();
        if (bookings.containsKey(bookingID)) {
            Booking booking = bookings.get(bookingID);
            if (booking.custumerName().equals(currentUser)) {
                Booking cancelledBooking = new Booking(booking.id(), booking.custumerName(),
                        booking.destination(),
                        booking.startDate(),
                        booking.endDate(),
                        BookingStatus.CANCELLED,
                        Category.TREASURES
                );
                bookings.put(bookingID, cancelledBooking);
                return Optional.of(cancelledBooking);
            }
        }
        return Optional.empty();
    }

    public List<Booking> findPackagesBookingByCategory(Category category) {
        return bookings.values().stream()
                .filter(booking -> category.equals(booking.category()))
                .toList();
    }
}
