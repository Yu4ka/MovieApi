package com.cinema.movie_api.infraestructure.persistence.Repository;

import com.cinema.movie_api.infraestructure.persistence.Entities.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<MovieEntity, Long> {
}
