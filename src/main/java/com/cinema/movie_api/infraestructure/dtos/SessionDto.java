package com.cinema.movie_api.infraestructure.dtos;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionDto{
    private Long id;
    private Movie movie;
    private CinemaRoom cinemaRoom;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int availableSeats;
    private Long movieId;
    private Long cinemaRoomId;

    public SessionDto(Long id, Movie movie, CinemaRoom cinemaRoom, LocalDateTime startTime, LocalDateTime endTime, int availableSeats) {
        this.id = id;
        this.movie = movie;
        this.cinemaRoom = cinemaRoom;
        this.startTime = startTime;
        this.endTime = endTime;
        this.availableSeats = availableSeats;
    }
}
