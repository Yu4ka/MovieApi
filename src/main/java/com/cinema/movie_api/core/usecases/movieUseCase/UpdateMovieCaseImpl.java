package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.gateway.MovieGateway;

public class UpdateMovieCaseImpl implements UpdateMovieCase{

    private final MovieGateway movieGateway;

    public UpdateMovieCaseImpl(MovieGateway movieGateway) {
        this.movieGateway = movieGateway;
    }

    @Override
    public Movie execute(Long id, Movie movie) {
        return movieGateway.updateMovie(id, movie);
    }
}
