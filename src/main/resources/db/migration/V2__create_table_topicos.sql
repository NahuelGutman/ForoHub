CREATE TABLE topicos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  titulo VARCHAR(255) NOT NULL,
  mensaje TEXT NOT NULL,
  curso VARCHAR(100) NOT NULL,
  fecha_creacion DATETIME NOT NULL,
  status VARCHAR(50),
  autor_id BIGINT,
  PRIMARY KEY (id),
  CONSTRAINT fk_topico_autor
    FOREIGN KEY (autor_id)
    REFERENCES usuarios(id)
);