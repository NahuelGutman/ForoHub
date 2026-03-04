package com.forohub.domain.topico;

import com.forohub.domain.topico.dto.TopicoActualizarRequest;
import com.forohub.domain.topico.dto.TopicoCrearRequest;
import com.forohub.domain.topico.dto.TopicoDetalleResponse;
import com.forohub.domain.topico.dto.TopicoListaResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;
    private final TopicoService service;

    public TopicoController(TopicoRepository repository, TopicoService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public List<TopicoListaResponse> listar() {
        return repository.findAll()
                .stream()
                .map(TopicoListaResponse::new)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoDetalleResponse> detalle(@PathVariable Long id) {
        Topico topico = service.obtenerPorId(id);
        return ResponseEntity.ok(new TopicoDetalleResponse(topico));
    }

    @PostMapping
    public ResponseEntity<TopicoDetalleResponse> crear(
            @RequestBody @Valid TopicoCrearRequest request,
            UriComponentsBuilder uriBuilder
    ) {
        Topico topico = service.crear(request);

        var uri = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(topico.getId())
                .toUri();

        return ResponseEntity.created(uri).body(new TopicoDetalleResponse(topico));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoDetalleResponse> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid TopicoActualizarRequest request
    ) {
        Topico actualizado = service.actualizar(id, request);
        return ResponseEntity.ok(new TopicoDetalleResponse(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok().build();
    }
}