package com.cinema.movie_api.infraestructure.mapper.ticket;

import com.cinema.movie_api.core.entities.Ticket;
import com.cinema.movie_api.infraestructure.dtos.TicketDto;
import org.springframework.stereotype.Component;

@Component
public class TicketDtoMapper {

    public Ticket toDomain(TicketDto tickerDto){
        return new Ticket(
                tickerDto.id(),
                tickerDto.user(),
                tickerDto.session(),
                tickerDto.purchaseDate(),
                tickerDto.identifier(),
                tickerDto.price()
        );
    }

    public TicketDto toDto(Ticket ticket){
        return new TicketDto(
                ticket.id(),
                ticket.user(),
                ticket.session(),
                ticket.purchaseDate(),
                ticket.identifier(),
                ticket.price()
        );
    }
}
