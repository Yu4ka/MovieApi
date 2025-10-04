package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;

import java.util.List;

public interface ListAllCinemaRoomCase {
    public List<CinemaRoom> execute();
}
