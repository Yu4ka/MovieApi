package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;

public interface FindMovieByIdCase {
    public Movie execute(Long id);
}
