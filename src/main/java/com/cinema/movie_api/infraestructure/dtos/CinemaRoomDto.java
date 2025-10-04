package com.cinema.movie_api.infraestructure.dtos;

public record CinemaRoomDto(Long id,
                            String name,
                            int capacity,
                            String type) {
}
