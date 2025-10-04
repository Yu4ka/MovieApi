package com.cinema.movie_api.infraestructure.presentation;

import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.usecases.movieUseCase.*;
import com.cinema.movie_api.infraestructure.dtos.MovieDto;
import com.cinema.movie_api.infraestructure.mapper.movie.MovieDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("movie")
@RequiredArgsConstructor
public class MovieController {

    private final CreateMovieCase createMovieCase;
    private final ListAllMovieCase listAllMovieCase;
    private final FindMovieByIdCase findMovieByIdCase;
    private final DeleteMovieCase deleteMovieCase;
    private final UpdateMovieCase updateMovieCase;
    private final MovieDtoMapper movieMapper;


    @GetMapping("/listAll")
    public ResponseEntity<List<MovieDto>> listAllMovie(){
        List<MovieDto> movieDtos = listAllMovieCase.execute()
                .stream()
                .map(movieMapper::toDto)
                .toList();
        return ResponseEntity.ok(movieDtos);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Map<String, Object>> findMovieById(@PathVariable Long id){
        Movie movie = findMovieByIdCase.execute(id);
        Map<String, Object> response = new HashMap<>();
        if(movie != null){
            response.put("Message", "Movie founded successfully.");
            response.put("Data", movieMapper.toDto(movie));
        }else{
            response.put("Message", "Movie not founded.");
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> createMovie(@RequestBody MovieDto movieDto){
        Movie movie = createMovieCase.execute(movieMapper.toDomain(movieDto));
        Map<String, Object> response = new HashMap<>();
        response.put("Message", "Movie created successfully.");
        response.put("Data", movieMapper.toDto(movie));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateMovie(@PathVariable Long id, @RequestBody MovieDto movieDto){
        Movie movie = updateMovieCase.execute(id, movieMapper.toDomain(movieDto));
        Map<String, Object> response = new HashMap<>();
        if(movie!=null){
            response.put("Message", "Movie updated successfully.");
            response.put("Data", movieMapper.toDto(movie));
        }else{
            response.put("Message", "Movie not founded.");
        }
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,Object>> deleteMovie(@PathVariable Long id){
        Movie movie = findMovieByIdCase.execute(id);
        Map<String, Object> response = new HashMap<>();
        if(movie!=null){
            deleteMovieCase.execute(id);
            response.put("Message", "Movie deleted successfully.");
        }else{
            response.put("Message", "Movie not founded.");
        }
        return ResponseEntity.ok(response);
    }
}
