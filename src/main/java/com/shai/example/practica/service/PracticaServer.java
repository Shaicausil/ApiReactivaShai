package com.shai.example.practica.service;

import com.shai.example.practica.model.practicaModel;
import com.shai.example.practica.repository.PracticaRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PracticaServer {

    private final PracticaRepository practicaRepository;

    public PracticaServer(PracticaRepository practicaRepository) {
        this.practicaRepository = practicaRepository;
    }

    public Flux<practicaModel> listar() {
        return practicaRepository.findAll();
    }

    public Mono<practicaModel> guardar(practicaModel practicaModel) {
        return practicaRepository.save(practicaModel);
    }

    public Mono<practicaModel> actualizar(Long id, practicaModel practicaModel) {
        return practicaRepository.findById(id)
                .flatMap(p -> {
                    p.setNombre(practicaModel.getNombre());
                    p.setTelefono(practicaModel.getTelefono());
                    return practicaRepository.save(p);
                });
    }

    public Mono<practicaModel> obtenerPorID(Long id) {
        return practicaRepository.findById(id);
    }

    public Mono<Void> eliminar(Long id) {
        return practicaRepository.deleteById(id);
    }
}



