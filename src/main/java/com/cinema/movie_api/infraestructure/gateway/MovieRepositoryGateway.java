package com.cinema.movie_api.infraestructure.gateway;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.gateway.MovieGateway;
import com.cinema.movie_api.infraestructure.mapper.movie.MovieEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import com.cinema.movie_api.infraestructure.persistence.Repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class MovieRepositoryGateway implements MovieGateway {

    private final MovieRepository movieRepository;
    private final MovieEntityMapper mapper;

    @Override
    public Movie createMovie(Movie movie) {
        MovieEntity movieEntity = mapper.toEntity(movie);
        MovieEntity newMovie = movieRepository.save(movieEntity);
        return mapper.toDomain(newMovie);
    }

    @Override
    public List<Movie> listAllMovie() {
        List<MovieEntity> movies = movieRepository.findAll();
        return movies.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Movie findMovieById(Long id) {
        MovieEntity movieEntity = movieRepository.findById(id).orElse(null);
        if(movieEntity!= null){
            return mapper.toDomain(movieEntity);
        }else{
            return null;
        }
    }

    @Override
    public Movie updateMovie(Long id, Movie movie) {
        Optional<MovieEntity> movieEntity = movieRepository.findById(id);
        if(movieEntity.isPresent()){
            MovieEntity newMovie = mapper.toEntity(movie);
            newMovie.setId(id);
            MovieEntity updatedMovie = movieRepository.save(newMovie);
            return mapper.toDomain(updatedMovie);
        }
        return null;
    }

    @Override
    public void deleteMovie(Long id) {
        MovieEntity movieEntity = movieRepository.findById(id).orElse(null);
        if(movieEntity!= null){
            movieRepository.deleteById(id);
        }
    }
}
