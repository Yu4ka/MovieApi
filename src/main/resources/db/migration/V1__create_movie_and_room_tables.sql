-- V1_create_table_movie.sql

-- Tabela para a entidade Movie
CREATE TABLE tb_movie (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    genre VARCHAR(50) NOT NULL,
    director VARCHAR(255),
    duration_minutes INTEGER NOT NULL,
    image_url VARCHAR(255)
);

-- Tabela para a entidade CinemaRoom
CREATE TABLE tb_cinema_room (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    capacity INTEGER NOT NULL,
    type VARCHAR(50)
);