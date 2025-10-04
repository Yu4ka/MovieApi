package com.cinema.movie_api.core.gateway;

import com.cinema.movie_api.core.entities.Movie;

import java.util.List;

public interface MovieGateway {

    Movie createMovie(Movie movie);

    List<Movie> listAllMovie();

    Movie findMovieById(Long id);

    void deleteMovie(Long id);

    Movie updateMovie(Long id, Movie movie);
}
