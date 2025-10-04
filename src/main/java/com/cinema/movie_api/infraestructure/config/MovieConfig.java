package com.cinema.movie_api.infraestructure.config;

import com.cinema.movie_api.core.gateway.MovieGateway;
import com.cinema.movie_api.core.usecases.movieUseCase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MovieConfig {

    @Bean
    public CreateMovieCase createMovie(MovieGateway movieGateway){
        return new CreateMovieCaseImpl(movieGateway);
    }

    @Bean
    public ListAllMovieCase listAllMovie(MovieGateway movieGateway){
        return new ListAllMovieCaseImpl(movieGateway);
    }

    @Bean
    public FindMovieByIdCase findMovieById(MovieGateway movieGateway){
        return new FindMovieByIdCaseImpl(movieGateway);
    }

    @Bean
    public DeleteMovieCase deleteMovie(MovieGateway movieGateway){
        return new DeleteMovieCaseImpl(movieGateway);
    }

    @Bean
    public UpdateMovieCase updateMovie(MovieGateway movieGateway){
        return new UpdateMovieCaseImpl(movieGateway);
    }


}
