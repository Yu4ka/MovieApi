package com.cinema.movie_api.infraestructure.gateway;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.core.gateway.SessionGateway;
import com.cinema.movie_api.infraestructure.mapper.session.SessionEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.SessionEntity;
import com.cinema.movie_api.infraestructure.persistence.Repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SessionRepositoryGateway implements SessionGateway {
    private final SessionRepository sessionRepository;
    private final SessionEntityMapper mapper;


    @Override
    public Session scheduleSession(Session session) {
        SessionEntity sessionEntity = mapper.toEntity(session);
        return mapper.toDomain(sessionRepository.save(sessionEntity));
    }

    @Override
    public boolean hasConflict(CinemaRoom cinemaRoom, LocalDateTime startTime, LocalDateTime endTime) {
        return sessionRepository.findAll().stream()
                .filter(existingSession -> existingSession.getRoom().getId().equals(cinemaRoom.id()))
                .anyMatch(existingSession -> {
                    return (startTime.isBefore(existingSession.getEndTime()) &&
                            endTime.isAfter(existingSession.getStartTime()));
                });
    }
}
