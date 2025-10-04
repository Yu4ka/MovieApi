package com.cinema.movie_api.core.usecases.sessionUseCase;

import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.core.gateway.SessionGateway;
import com.cinema.movie_api.infraestructure.exception.DuplicateSessionException;

public class ScheduleSessionCaseImpl implements ScheduleSessionCase{

    private final SessionGateway sessionGateway;

    public ScheduleSessionCaseImpl(SessionGateway sessionGateway) {
        this.sessionGateway = sessionGateway;
    }

    @Override
    public Session execute(Session session) {
        return sessionGateway.scheduleSession(session);
    }
}
