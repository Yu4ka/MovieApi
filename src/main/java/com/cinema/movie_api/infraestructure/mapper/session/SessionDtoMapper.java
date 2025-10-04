package com.cinema.movie_api.infraestructure.mapper.session;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.infraestructure.dtos.SessionDto;
import com.cinema.movie_api.infraestructure.mapper.cinemaRoom.CinemaRoomEntityMapper;
import com.cinema.movie_api.infraestructure.mapper.movie.MovieEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.SessionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SessionDtoMapper {

    private final MovieEntityMapper movieEntityMapper;
    private final CinemaRoomEntityMapper cinemaRoomEntityMapper;
    public Session toDomain(SessionDto sessionDto){
        return new Session(
                sessionDto.getId(),
                sessionDto.getMovie(),
                sessionDto.getCinemaRoom(),
                sessionDto.getStartTime(),
                sessionDto.getEndTime(),
                sessionDto.getAvailableSeats()
        );
    }

    public SessionDto toDto(Session session){
        MovieEntity movieEntity = movieEntityMapper.toEntity(session.movie());

        CinemaRoomEntity cinemRoomEntity = cinemaRoomEntityMapper.toEntity(session.room());
        return new SessionDto(
                session.id(),
                session.movie(),
                session.room(),
                session.startTime(),
                session.endTime(),
                session.availableSeats()
        );
    }
}
