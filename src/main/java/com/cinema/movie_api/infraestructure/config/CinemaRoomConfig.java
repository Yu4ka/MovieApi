package com.cinema.movie_api.infraestructure.config;

import com.cinema.movie_api.core.gateway.CinemaRoomGateway;
import com.cinema.movie_api.core.usecases.cinemaRoomUseCase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CinemaRoomConfig {

    @Bean
    public CreateCinemaRoomCase createCinemaRoomCase(CinemaRoomGateway cinemaRoomGateway){
        return new CreateCinemaRoomCaseImpl(cinemaRoomGateway);
    }

    @Bean
    public ListAllCinemaRoomCase listAllCinemaRoomCase(CinemaRoomGateway cinemaRoomGateway){
        return new ListAllCinemaRoomCaseImpl(cinemaRoomGateway);
    }

    @Bean
    public FindCinemaRoomByIdCase findCinemaRoomByIdCase(CinemaRoomGateway cinemaRoomGateway){
        return new FindCinemaRoomByIdCaseImpl(cinemaRoomGateway);
    }
}
