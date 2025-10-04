package com.cinema.movie_api.infraestructure.config;

import com.cinema.movie_api.core.gateway.SessionGateway;
import com.cinema.movie_api.core.usecases.sessionUseCase.ScheduleSessionCase;
import com.cinema.movie_api.core.usecases.sessionUseCase.ScheduleSessionCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SessionConfig {

    @Bean
    public ScheduleSessionCase scheduleSessionCase(SessionGateway sessionGateway){
        return new ScheduleSessionCaseImpl(sessionGateway);
    }
}
