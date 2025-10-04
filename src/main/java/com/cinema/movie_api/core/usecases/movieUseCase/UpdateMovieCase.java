package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;

public interface UpdateMovieCase {
    public Movie execute(Long id, Movie movie);
}
