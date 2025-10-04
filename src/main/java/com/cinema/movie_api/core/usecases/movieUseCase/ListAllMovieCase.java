package com.cinema.movie_api.core.usecases.movieUseCase;

import com.cinema.movie_api.core.entities.Movie;

import java.util.List;

public interface ListAllMovieCase {
    public List<Movie> execute();
}
