package dev.ia;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class BookingService {

    private final Map<Long, Booking> bookings = new HashMap<>();

    public BookingService(){
        bookings.put(123L, new Booking(123L, "Khetlen Lopes", "Brasilia",
                LocalDate.now().plusMonths(2).plusDays(2),
                LocalDate.now().plusMonths(2),
                BookingStatus.CONFIRMED));
        bookings.put(456L, new Booking(456L, "Barbara Carvalho", "Rio",
                LocalDate.now().plusMonths(3).plusDays(3),
                LocalDate.now().plusMonths(3),
                BookingStatus.CANCELLED));
    }

    public Optional<Booking> getBookgingDetail(long bookingiD){
        return  Optional.ofNullable(bookings.get(bookingiD));
    }

    public Optional<Booking> cancelBooking(long bookingID, String custumerLastName){
        if(bookings.containsKey(bookingID)){
            Booking booking = bookings.get(bookingID);
            if(booking.custumerName().endsWith(custumerLastName)){
                Booking cancelledBooking = new Booking(booking.id(), booking.custumerName(),
                        booking.destination(),
                        booking.startDate(),
                        booking.endDate(),
                        BookingStatus.CANCELLED);
                bookings.put(bookingID, cancelledBooking);
                return Optional.of(cancelledBooking);
            }
        }
        return Optional.empty();
    }
}
