package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.gateway.MovieGateway;

public class DeleteMovieCaseImpl implements DeleteMovieCase{

    private final MovieGateway movieGateway;

    public DeleteMovieCaseImpl(MovieGateway movieGateway) {
        this.movieGateway = movieGateway;
    }

    @Override
    public void execute(Long id) {
        movieGateway.deleteMovie(id);
    }
}
