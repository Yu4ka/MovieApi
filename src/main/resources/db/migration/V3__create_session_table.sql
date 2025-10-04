-- V3__create_session_table.sql

-- Tabela para a entidade Session
CREATE TABLE tb_session (
    id BIGSERIAL PRIMARY KEY,
    movie_id BIGINT NOT NULL,
    room_id BIGINT NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    available_seats INTEGER NOT NULL,
    CONSTRAINT fk_session_movie FOREIGN KEY (movie_id) REFERENCES tb_movie (id),
    CONSTRAINT fk_session_room FOREIGN KEY (room_id) REFERENCES tb_cinema_room (id)
);

-- Adiciona a chave estrangeira do ticket para a sessão (não precisa de um novo arquivo de migração para isso)
ALTER TABLE tb_ticket
    ADD COLUMN session_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_ticket_session FOREIGN KEY (session_id) REFERENCES tb_session (id);
