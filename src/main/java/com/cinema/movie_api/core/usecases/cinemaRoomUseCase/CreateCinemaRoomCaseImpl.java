package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.gateway.CinemaRoomGateway;

public class CreateCinemaRoomCaseImpl implements CreateCinemaRoomCase{
    private final CinemaRoomGateway cinemaRoomGateway;

    public CreateCinemaRoomCaseImpl(CinemaRoomGateway cinemaRoomGateway) {
        this.cinemaRoomGateway = cinemaRoomGateway;
    }

    @Override
    public CinemaRoom execute(CinemaRoom cinemaRoom) {
        return cinemaRoomGateway.createCinemaRoom(cinemaRoom);
    }
}
