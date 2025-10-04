package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.gateway.CinemaRoomGateway;

public class FindCinemaRoomByIdCaseImpl implements FindCinemaRoomByIdCase{

    private final CinemaRoomGateway cinemaRoomGateway;

    public FindCinemaRoomByIdCaseImpl(CinemaRoomGateway cinemaRoomGateway) {
        this.cinemaRoomGateway = cinemaRoomGateway;
    }

    @Override
    public CinemaRoom execute(Long id) {
        return cinemaRoomGateway.findCinemaRoomById(id);
    }
}
