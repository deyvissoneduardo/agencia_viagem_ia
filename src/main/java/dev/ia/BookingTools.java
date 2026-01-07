package dev.ia;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class BookingTools {

    @Inject
    BookingService service;

    @Tool("Obtem detalhes completos de uma reserva com base no seu número de identificação (bookingid)")
    public String getBookingDetails(long bookingid) {
        return service.getBookgingDetail(bookingid)
                .map(Booking::toString)
                .orElse("Nao encontrado");
    }

    @Tool("""
            Cancela uma reserva existente
            Para confirmar o cancelamento, é necessario informar o ID da reserva (bookingid)
            o usuario deve esta autenticado
            """)
    public String cancelBooking(long bookingId) {
        return service.cancelBooking(bookingId)
                .map(booking -> "Reserva" + bookingId + "cancelada " + booking.status())
                .orElse("Não encontrado");
    }

    @Tool("Lista os pacotes de viagem disponiveis para uma determinada categoria (ex: TREASURES, ADVENTURE)")
    public String listPackgesByCategory(Category category) {
        List<Booking> packages = service.findPackagesBookingByCategory(category);
        if (packages.isEmpty()) {
            return "Não á pacotes";
        }
        return "Pacotes " + category + packages.stream().map(Booking::destination).toList();
    }
}
