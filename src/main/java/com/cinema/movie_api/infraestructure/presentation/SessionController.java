package com.cinema.movie_api.infraestructure.presentation;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.entities.Session;
import com.cinema.movie_api.core.usecases.cinemaRoomUseCase.FindCinemaRoomByIdCase;
import com.cinema.movie_api.core.usecases.movieUseCase.FindMovieByIdCase;
import com.cinema.movie_api.core.usecases.sessionUseCase.ScheduleSessionCase;
import com.cinema.movie_api.infraestructure.dtos.SessionDto;
import com.cinema.movie_api.infraestructure.mapper.session.SessionDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("session")
@RequiredArgsConstructor
public class SessionController {

    private final ScheduleSessionCase scheduleSessionCase;
    private final FindMovieByIdCase findMovieByIdCase;
    private final FindCinemaRoomByIdCase findCinemaRoomByIdCase;
    private final SessionDtoMapper sessionDtoMapper;

    @PostMapping("/schedule")
    public ResponseEntity<Map<String, Object>> scheduleSession(@RequestBody SessionDto sessionDto){
        CinemaRoom cinemaRoom = findCinemaRoomByIdCase.execute(sessionDto.getMovieId());
        sessionDto.setCinemaRoom(cinemaRoom);
        sessionDto.setMovie(findMovieByIdCase.execute(sessionDto.getMovieId()));
        sessionDto.setAvailableSeats(cinemaRoom.capacity());
        Session session = scheduleSessionCase.execute(sessionDtoMapper.toDomain(sessionDto));
        Map<String, Object> response = new HashMap<>();
        response.put("Message", "Session scheduled successfully.");
        response.put("Data", sessionDtoMapper.toDto(session));
        return ResponseEntity.ok(response);
    }
}
