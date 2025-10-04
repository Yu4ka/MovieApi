package com.cinema.movie_api.core.usecases.sessionUseCase;

import com.cinema.movie_api.core.entities.Session;

public interface ScheduleSessionCase {
    public Session execute(Session session);
}
