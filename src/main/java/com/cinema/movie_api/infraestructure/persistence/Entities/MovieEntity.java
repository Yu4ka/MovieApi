package com.cinema.movie_api.infraestructure.persistence.Entities;
import com.cinema.movie_api.core.enums.Genre;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_movie")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private Genre genre;
    private String director;
    private Integer durationMinutes;
    private String imageUrl;
}
