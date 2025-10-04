package com.cinema.movie_api.infraestructure.persistence.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_session")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private MovieEntity movie;
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private CinemaRoomEntity room;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int availableSeats;
}
