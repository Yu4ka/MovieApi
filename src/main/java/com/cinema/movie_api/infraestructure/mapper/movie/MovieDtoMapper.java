package com.cinema.movie_api.infraestructure.mapper.movie;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.infraestructure.dtos.MovieDto;
import org.springframework.stereotype.Component;

@Component
public class MovieDtoMapper {

    public MovieDto toDto(Movie movie){
        return new MovieDto(
                movie.id(),
                movie.title(),
                movie.description(),
                movie.genre(),
                movie.director(),
                movie.durationMinutes(),
                movie.imageUrl()
        );
    }

    public Movie toDomain(MovieDto movieDto){
        return new Movie(
                movieDto.id(),
                movieDto.title(),
                movieDto.description(),
                movieDto.genre(),
                movieDto.director(),
                movieDto.durationMinutes(),
                movieDto.imageUrl()
        );
    }
}
