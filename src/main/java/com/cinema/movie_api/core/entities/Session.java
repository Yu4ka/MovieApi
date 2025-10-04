package com.cinema.movie_api.core.entities;


import java.time.LocalDateTime;

public record Session(
        Long id,
        Movie movie,
        CinemaRoom room,
        LocalDateTime startTime,
        LocalDateTime endTime,
        int availableSeats
) { }
