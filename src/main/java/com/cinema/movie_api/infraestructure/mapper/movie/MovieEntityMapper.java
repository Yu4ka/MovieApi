package com.cinema.movie_api.infraestructure.mapper.movie;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import org.springframework.stereotype.Component;

@Component
public class MovieEntityMapper {

    public MovieEntity toEntity(Movie movie){
        return new MovieEntity(
                movie.id(),
                movie.title(),
                movie.description(),
                movie.genre(),
                movie.director(),
                movie.durationMinutes(),
                movie.imageUrl()
        );
    };

    public Movie toDomain(MovieEntity movieEntity){
        return new Movie(
                movieEntity.getId(),
                movieEntity.getTitle(),
                movieEntity.getDirector(),
                movieEntity.getGenre(),
                movieEntity.getDirector(),
                movieEntity.getDurationMinutes(),
                movieEntity.getImageUrl()
        );
    }
}
