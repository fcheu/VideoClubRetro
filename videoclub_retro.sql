CREATE DATABASE IF NOT EXISTS videoclub_retro CHARACTER SET utf8mb4;
USE videoclub_retro;

CREATE TABLE OBRA (
    id_obra INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    anio INT NOT NULL,
    genero VARCHAR(50) NOT NULL,
    tipo_obra VARCHAR(20) NOT NULL,

    PRIMARY KEY (id_obra),
    CHECK (tipo_obra IN ('Pelicula', 'Serie'))
);

CREATE TABLE FORMATO (
    id_formato INT NOT NULL AUTO_INCREMENT,
    nombre_formato VARCHAR(20) NOT NULL,

    PRIMARY KEY (id_formato),
    UNIQUE (nombre_formato)
);

CREATE TABLE PELICULA (
    id_obra INT NOT NULL,
    duracion INT NOT NULL,

    PRIMARY KEY (id_obra),
    FOREIGN KEY (id_obra) REFERENCES OBRA(id_obra),
    CHECK (duracion > 0)
);

CREATE TABLE SERIE (
    id_obra INT NOT NULL,
    temporadas INT NOT NULL,
    episodios INT NOT NULL,

    PRIMARY KEY (id_obra),
    FOREIGN KEY (id_obra) REFERENCES OBRA(id_obra),
    CHECK (temporadas > 0),
    CHECK (episodios > 0)
);

CREATE TABLE EJEMPLAR (
    id_ejemplar INT NOT NULL AUTO_INCREMENT,
    id_obra INT NOT NULL,
    id_formato INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Disponible',

    PRIMARY KEY (id_ejemplar),
    FOREIGN KEY (id_obra) REFERENCES OBRA(id_obra),
    FOREIGN KEY (id_formato) REFERENCES FORMATO(id_formato),
    CHECK (estado IN ('Disponible', 'Arrendado'))
);



INSERT INTO FORMATO
VALUES (1, 'DVD');

INSERT INTO FORMATO
VALUES (2, 'VHS');

-- Peliculas:

INSERT INTO OBRA
VALUES (1, 'Aftersun', 2022, 'Drama', 'Pelicula');

INSERT INTO PELICULA
VALUES (1, 102);


INSERT INTO OBRA
VALUES (2, 'Jurassic Park', 1993, 'Aventura', 'Pelicula');

INSERT INTO PELICULA
VALUES (2, 127);


INSERT INTO OBRA
VALUES (3, 'Obsession', 2026, 'Terror', 'Pelicula');

INSERT INTO PELICULA
VALUES (3, 108);

-- Series:

INSERT INTO OBRA
VALUES (4, 'Evangelion', 1995, 'Anime', 'Serie');

INSERT INTO SERIE
VALUES (4, 1, 26);


INSERT INTO OBRA
VALUES (5, 'Game of thrones', 2011, 'Fantasia', 'Serie');

INSERT INTO SERIE
VALUES (5, 8, 73);


INSERT INTO OBRA
VALUES (6, 'South Park', 1997, 'Comedia', 'Serie');

INSERT INTO SERIE
VALUES (6, 26, 321);

-- Estado de la obra:

INSERT INTO EJEMPLAR
VALUES (1, 1, 1, 'Disponible');

INSERT INTO EJEMPLAR
VALUES (2, 1, 2, 'Arrendado');

INSERT INTO EJEMPLAR
VALUES (3, 2, 1, 'Disponible');

INSERT INTO EJEMPLAR
VALUES (4, 3, 2, 'Disponible');

INSERT INTO EJEMPLAR
VALUES (5, 4, 1, 'Disponible');

INSERT INTO EJEMPLAR
VALUES (6, 5, 2, 'Arrendado');

INSERT INTO EJEMPLAR
VALUES (7, 6, 1, 'Disponible');

COMMIT;


