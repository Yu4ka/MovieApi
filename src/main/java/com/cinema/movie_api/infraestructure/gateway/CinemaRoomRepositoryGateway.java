package com.cinema.movie_api.infraestructure.gateway;

import com.cinema.movie_api.core.entities.CinemaRoom;
import com.cinema.movie_api.core.gateway.CinemaRoomGateway;
import com.cinema.movie_api.infraestructure.mapper.cinemaRoom.CinemaRoomEntityMapper;
import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import com.cinema.movie_api.infraestructure.persistence.Repository.CinemaRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CinemaRoomRepositoryGateway implements CinemaRoomGateway {
    private final CinemaRoomEntityMapper mapper;
    private final CinemaRoomRepository cinemaRoomRepository;

    @Override
    public CinemaRoom createCinemaRoom(CinemaRoom cinemaRoom) {
        CinemaRoomEntity cinemaRoomEntity = mapper.toEntity(cinemaRoom);
        CinemaRoomEntity newCinemaRoom = cinemaRoomRepository.save(cinemaRoomEntity);
        return mapper.toDomain(newCinemaRoom);
    }

    @Override
    public List<CinemaRoom> listAllCinemaRoom() {
        return cinemaRoomRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public CinemaRoom findCinemaRoomById(Long id) {
        CinemaRoomEntity cinemaRoomEntity = cinemaRoomRepository.findById(id).orElse(null);
        if(cinemaRoomEntity!= null){
            return mapper.toDomain(cinemaRoomEntity);
        }else{
            return null;
        }
    }
}
