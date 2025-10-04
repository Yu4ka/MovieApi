package com.cinema.movie_api.infraestructure.dtos;

import com.cinema.movie_api.core.enums.Genre;

public record MovieDto(Long id,
                       String title,
                       String description,
                       Genre genre,
                       String director,
                       int durationMinutes,
                       String imageUrl) {
}
