package com.cinema.movie_api.core.entities;

import java.time.LocalDateTime;

public record Ticket (
        Long id,
        User user,
        Session session,
        LocalDateTime purchaseDate,
        String identifier,
        double price
){
}
