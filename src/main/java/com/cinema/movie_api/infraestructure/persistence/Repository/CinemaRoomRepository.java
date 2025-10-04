package com.cinema.movie_api.infraestructure.persistence.Repository;

import com.cinema.movie_api.infraestructure.persistence.Entities.CinemaRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaRoomRepository extends JpaRepository<CinemaRoomEntity, Long> {
}
