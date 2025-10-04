package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;

public interface CreateMovieCase {

    public Movie execute(Movie movie);

}
