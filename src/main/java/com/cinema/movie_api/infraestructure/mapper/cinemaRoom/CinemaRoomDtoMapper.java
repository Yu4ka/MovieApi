package com.cinema.movie_api.infraestructure.mapper.cinemaRoom;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.infraestructure.dtos.CinemaRoomDto;
import org.springframework.stereotype.Component;

@Component
public class CinemaRoomDtoMapper {

    public CinemaRoomDto toDto(CinemaRoom cinemaRoom){
        return new CinemaRoomDto(
                cinemaRoom.id(),
                cinemaRoom.name(),
                cinemaRoom.capacity(),
                cinemaRoom.type()
        );
    }

    public CinemaRoom toDomain(CinemaRoomDto cinemaRoomDto){
        return new CinemaRoom(
                cinemaRoomDto.id(),
                cinemaRoomDto.name(),
                cinemaRoomDto.capacity(),
                cinemaRoomDto.type()
        );
    }
}
