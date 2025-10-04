package com.cinema.movie_api.infraestructure.mapper.ticket;

import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.core.entities.Ticket;
import com.cinema.movie_api.core.entities.User;
import com.cinema.movie_api.infraestructure.mapper.session.SessionEntityMapper;
import com.cinema.movie_api.infraestructure.mapper.user.UserEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.SessionEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.TicketEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketEntityMapper {

    private final UserEntityMapper userEntityMapper;
    private final SessionEntityMapper sessionEntityMapper;

    public TicketEntity toEntity(Ticket ticket){

        UserEntity userEntity = userEntityMapper.toEntity(ticket.user());
        SessionEntity sessionEntity = sessionEntityMapper.toEntity(ticket.session());
        return new TicketEntity(
                ticket.id(),
                userEntity,
                sessionEntity,
                ticket.purchaseDate(),
                ticket.identifier(),
                ticket.price()
        );
    };

    public Ticket toDomain(TicketEntity ticketEntity){
        User user = userEntityMapper.toDomain(ticketEntity.getUser());
        Session session = sessionEntityMapper.toDomain(ticketEntity.getSession());
        return new Ticket(
                ticketEntity.getId(),
                user,
                session,
                ticketEntity.getPurchaseDate(),
                ticketEntity.getIdentifier(),
                ticketEntity.getPrice()
        );
    }

}
