package com.cinema.movie_api.core.entities;

public record CinemaRoom(
        Long id,
        String name,
        int capacity,
        String type
) { }
