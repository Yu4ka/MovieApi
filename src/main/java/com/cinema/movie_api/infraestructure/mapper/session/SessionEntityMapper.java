package com.cinema.movie_api.infraestructure.mapper.session;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.infraestructure.mapper.cinemaRoom.CinemaRoomEntityMapper;
import com.cinema.movie_api.infraestructure.mapper.movie.MovieEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.SessionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SessionEntityMapper {

    private final MovieEntityMapper movieEntityMapper;
    private final CinemaRoomEntityMapper cinemaRoomEntityMapper;

    public SessionEntity toEntity(Session session){
        MovieEntity movieEntity = movieEntityMapper.toEntity(session.movie());

        CinemaRoomEntity cinemRoomEntity = cinemaRoomEntityMapper.toEntity(session.room());
        return new SessionEntity(
                session.id(),
                movieEntity,
                cinemRoomEntity,
                session.startTime(),
                session.endTime(),
                session.availableSeats()
        );
    }

    public Session toDomain(SessionEntity sessionEntity){
        Movie movie = movieEntityMapper.toDomain(sessionEntity.getMovie());

        CinemaRoom cinemaRoom = cinemaRoomEntityMapper.toDomain(sessionEntity.getRoom());
        return new Session(
                sessionEntity.getId(),
                movie,
                cinemaRoom,
                sessionEntity.getStartTime(),
                sessionEntity.getEndTime(),
                sessionEntity.getAvailableSeats()
        );
    }
}
