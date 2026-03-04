package com.forohub.domain.topico;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;
    private String curso;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    private String status;

    public Topico() {
    }

    public Topico(Long id, String titulo, String mensaje, String curso, LocalDateTime fechaCreacion, String status) {
        this.id = id;
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.curso = curso;
        this.fechaCreacion = fechaCreacion;
        this.status = status;
    }

    public Topico(String titulo, String mensaje, String curso) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.curso = curso;
        this.fechaCreacion = LocalDateTime.now();
        this.status = "ABIERTO";
    }

    // Getters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensaje() { return mensaje; }
    public String getCurso() { return curso; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getStatus() { return status; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public void setCurso(String curso) { this.curso = curso; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public void setStatus(String status) { this.status = status; }
}