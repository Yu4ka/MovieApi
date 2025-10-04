-- Tabela para a entidade User
CREATE TABLE tb_user (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Tabela para a entidade Ticket
CREATE TABLE tb_ticket (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    purchase_date TIMESTAMP NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    identifier VARCHAR(255) UNIQUE NOT NULL,
    CONSTRAINT fk_ticket_user FOREIGN KEY (user_id) REFERENCES tb_user (id)
);