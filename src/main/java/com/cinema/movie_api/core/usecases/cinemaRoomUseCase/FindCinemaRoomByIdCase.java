package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;

public interface FindCinemaRoomByIdCase {
    public CinemaRoom execute(Long id);
}
