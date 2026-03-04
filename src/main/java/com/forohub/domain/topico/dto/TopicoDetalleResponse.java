package com.forohub.domain.topico.dto;

import com.forohub.domain.topico.Topico;

import java.time.LocalDateTime;

public record TopicoDetalleResponse(

        Long id,
        String titulo,
        String mensaje,
        String curso,
        LocalDateTime fechaCreacion

) {

    public TopicoDetalleResponse(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso(),
                topico.getFechaCreacion()
        );
    }

}