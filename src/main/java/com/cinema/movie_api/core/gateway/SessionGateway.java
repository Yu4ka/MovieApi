package com.cinema.movie_api.core.gateway;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Session;

import java.time.LocalDateTime;

public interface SessionGateway {
    Session scheduleSession(Session session);
    boolean hasConflict(CinemaRoom cinemaRoom, LocalDateTime startTime, LocalDateTime endTime);
}
