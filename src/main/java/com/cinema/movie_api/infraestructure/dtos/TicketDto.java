package com.cinema.movie_api.infraestructure.dtos;

import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.core.entities.User;

import java.time.LocalDateTime;

public record TicketDto(Long id,
                        User user,
                        Session session,
                        LocalDateTime purchaseDate,
                        String identifier,
                        double price) {
}
