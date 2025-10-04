package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.gateway.MovieGateway;

import java.util.List;

public class ListAllMovieCaseImpl implements ListAllMovieCase {

    private final MovieGateway movieGateway;

    public ListAllMovieCaseImpl(MovieGateway movieGateway) {
        this.movieGateway = movieGateway;
    }

    @Override
    public List<Movie> execute() {
        return movieGateway.listAllMovie();
    }
}
