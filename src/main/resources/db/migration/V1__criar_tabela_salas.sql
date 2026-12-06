
CREATE TABLE salas (
    id          BIGSERIAL    PRIMARY KEY,
    nome        VARCHAR(120) NOT NULL,
    localizacao VARCHAR(200) NOT NULL,
    capacidade  INTEGER      NOT NULL,
    ativa       BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_salas_capacidade CHECK (capacidade > 0)
);
