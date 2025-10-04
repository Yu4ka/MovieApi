package com.cinema.movie_api.infraestructure.persistence.Repository;


import com.cinema.movie_api.infraestructure.persistence.Entities.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface SessionRepository extends JpaRepository<SessionEntity, Long> {
}
