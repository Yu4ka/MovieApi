package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;

public interface CreateCinemaRoomCase {
    public CinemaRoom execute(CinemaRoom cinemaRoom);
}
