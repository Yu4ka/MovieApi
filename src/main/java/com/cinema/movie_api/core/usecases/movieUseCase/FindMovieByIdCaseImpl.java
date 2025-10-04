package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.gateway.MovieGateway;

public class FindMovieByIdCaseImpl implements FindMovieByIdCase {

    public final MovieGateway movieGateway;

    public FindMovieByIdCaseImpl(MovieGateway movieGateway) {
        this.movieGateway = movieGateway;
    }

    @Override
    public Movie execute(Long id) {
        return movieGateway.findMovieById(id);
    }
}
