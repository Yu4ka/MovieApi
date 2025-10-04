package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.gateway.MovieGateway;

public class CreateMovieCaseImpl implements CreateMovieCase {

    private final MovieGateway movieGateway;

    public CreateMovieCaseImpl(MovieGateway movieGateway) {
        this.movieGateway = movieGateway;
    }

    @Override
    public Movie execute(Movie movie) {
        return movieGateway.createMovie(movie);
    }
}
