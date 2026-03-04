package com.forohub.domain.topico;

import com.forohub.domain.topico.dto.TopicoActualizarRequest;
import com.forohub.domain.topico.dto.TopicoCrearRequest;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    private final TopicoRepository repository;

    public TopicoService(TopicoRepository repository) {
        this.repository = repository;
    }

    public Topico crear(TopicoCrearRequest request) {
        Topico topico = new Topico(request.titulo(), request.mensaje(), request.curso());
        return repository.save(topico);
    }

    public Topico obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));
    }

    public Topico actualizar(Long id, TopicoActualizarRequest request) {
        Topico topico = obtenerPorId(id);

        topico.setTitulo(request.titulo());
        topico.setMensaje(request.mensaje());
        topico.setCurso(request.curso());

        return repository.save(topico);
    }

    public void eliminar(Long id) {
        Topico topico = obtenerPorId(id);
        repository.delete(topico);
    }
}