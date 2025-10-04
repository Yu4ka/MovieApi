package com.cinema.movie_api.infraestructure.mapper.cinemaRoom;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import org.springframework.stereotype.Component;

@Component
public class CinemaRoomEntityMapper {

    public CinemaRoomEntity toEntity(CinemaRoom cinemaRoom){
        return new CinemaRoomEntity(
                cinemaRoom.id(),
                cinemaRoom.name(),
                cinemaRoom.capacity(),
                cinemaRoom.type()
        );
    }

    public CinemaRoom toDomain(CinemaRoomEntity cinemaRoomEntity){
        return new CinemaRoom(
                cinemaRoomEntity.getId(),
                cinemaRoomEntity.getName(),
                cinemaRoomEntity.getCapacity(),
                cinemaRoomEntity.getType()
        );
    }

}
