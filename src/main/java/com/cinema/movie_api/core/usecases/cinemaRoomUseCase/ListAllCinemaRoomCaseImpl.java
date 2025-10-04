package com.cinema.movie_api.core.usecases.cinemaRoomUseCase;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.gateway.CinemaRoomGateway;

import java.util.List;

public class ListAllCinemaRoomCaseImpl implements ListAllCinemaRoomCase{

    private final CinemaRoomGateway cinemaRoomGateway;

    public ListAllCinemaRoomCaseImpl(CinemaRoomGateway cinemaRoomGateway) {
        this.cinemaRoomGateway = cinemaRoomGateway;
    }

    @Override
    public List<CinemaRoom> execute() {
        return cinemaRoomGateway.listAllCinemaRoom();
    }
}
