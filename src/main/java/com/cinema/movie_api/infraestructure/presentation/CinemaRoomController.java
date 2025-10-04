package com.cinema.movie_api.infraestructure.presentation;


import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Movie;
import com.cinema.movie_api.core.usecases.cinemaRoomUseCase.CreateCinemaRoomCase;
import com.cinema.movie_api.core.usecases.cinemaRoomUseCase.FindCinemaRoomByIdCase;
import com.cinema.movie_api.core.usecases.cinemaRoomUseCase.ListAllCinemaRoomCase;
import com.cinema.movie_api.infraestructure.dtos.CinemaRoomDto;
import com.cinema.movie_api.infraestructure.mapper.cinemaRoom.CinemaRoomDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("cinemaRoom")
@RequiredArgsConstructor
public class CinemaRoomController {
    private final ListAllCinemaRoomCase listAllCinemaRoomCase;
    private final CreateCinemaRoomCase createCinemaRoomCase;
    private final FindCinemaRoomByIdCase findCinemaRoomByIdCase;
    private final CinemaRoomDtoMapper mapper;

    @GetMapping("/listAll")
    public ResponseEntity<Map<String, Object>> listAllCinemaRoom(){
        List<CinemaRoomDto> cinemaRooms = listAllCinemaRoomCase.execute()
                .stream()
                .map(mapper::toDto)
                .toList();
        Map<String, Object> response = new HashMap<>();
        response.put("Message", "Cinema rooms founded successfully.");
        response.put("Data", cinemaRooms);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Map<String, Object>> findCinemaRoomById(@PathVariable Long id){
        CinemaRoom cinemaRoom = findCinemaRoomByIdCase.execute(id);
        Map<String, Object> response = new HashMap<>();
        if(cinemaRoom != null){
            response.put("Message", "Cinema room founded successfully.");
            response.put("Data", mapper.toDto(cinemaRoom));
        }else{
            response.put("Message", "Cinema room not founded.");
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> createCinemaRoom(@RequestBody CinemaRoomDto cinemaRoomDto){
        CinemaRoom cinemaRoom = createCinemaRoomCase.execute(mapper.toDomain(cinemaRoomDto));;
        Map<String, Object> response = new HashMap<>();
        response.put("Message", "Cinema room created successfully.");
        response.put("Data", mapper.toDto(cinemaRoom));
        return ResponseEntity.ok(response);
    }
}
