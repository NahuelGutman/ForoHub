package com.forohub.domain.topico.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicoCrearRequest(

        @NotBlank
        String titulo,

        @NotBlank
        String mensaje,

        @NotBlank
        String curso
) {
}