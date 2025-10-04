package com.cinema.movie_api.core.entities;

import com.cinema.movie_api.core.enums.Genre;

public record Movie(
        Long id,
        String title,
        String description,
        Genre genre,
        String director,
        int durationMinutes,
        String imageUrl
) { }
