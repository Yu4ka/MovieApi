package com.cinema.movie_api.core.gateway;

import com.cinema.movie_api.core.entities.CinemaRoom;

import java.util.List;

public interface CinemaRoomGateway {
    CinemaRoom createCinemaRoom(CinemaRoom cinemaRoom);
    List<CinemaRoom> listAllCinemaRoom();
    CinemaRoom findCinemaRoomById(Long id);
}
