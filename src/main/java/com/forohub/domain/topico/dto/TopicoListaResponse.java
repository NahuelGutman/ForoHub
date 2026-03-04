package com.forohub.domain.topico.dto;

import com.forohub.domain.topico.Topico;

import java.time.LocalDateTime;

public record TopicoListaResponse(

        Long id,
        String titulo,
        String mensaje,
        String curso,
        LocalDateTime fechaCreacion

) {

    public TopicoListaResponse(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso(),
                topico.getFechaCreacion()
        );
    }
}