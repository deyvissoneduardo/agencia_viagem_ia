package dev.ia;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BookingTools {

    @Inject
    BookingService service;

    @Tool("Obtem detalhes completos de uma reserva com base no seu número de identificação (bookingid)")
    public String getBookingDetails(long bookingid){
        return service.getBookgingDetail(bookingid)
                .map(Booking::toString)
                .orElse("Nao encontrado");
    }

    @Tool("""
            Cancela uma reserva existente
            Para confirmar o cancelamento, é necessario informar o ID da reserva (bookingid)
            e o último nome do cliente (custumerLastName)
            """)
    public String cancelBooking(long bookingid, String customerLastName){
        return service.cancelBooking(bookingid, customerLastName)
                .map(booking -> "Reserva" + bookingid + "cancelada " + booking.status())
                .orElse("Não encontrado");
    }
}
