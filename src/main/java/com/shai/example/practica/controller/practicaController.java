package com.shai.example.practica.controller;

import com.shai.example.practica.model.practicaModel;
import com.shai.example.practica.service.PracticaServer;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/api/practica")
public class practicaController {

    private final PracticaServer practicaServer;
    public practicaController(PracticaServer practicaServer) {
        this.practicaServer = practicaServer;
    }

    @GetMapping
    public Flux<practicaModel> listar() {
        return practicaServer.listar();
    }

    @PostMapping
    public Mono<practicaModel> guardar(@RequestBody practicaModel practicaModel) {
        return practicaServer.guardar(practicaModel);
    }

    @PutMapping("/{id}")
    public Mono<practicaModel> actualizar(@PathVariable long id, @RequestBody practicaModel practicaModel) {
        return practicaServer.actualizar(id, practicaModel);
    }

    @GetMapping("/{id}")
    public Mono<practicaModel> obtenerPorID(@PathVariable long id) {
        return practicaServer.obtenerPorID(id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> eliminar (@PathVariable long id) {
        return practicaServer.eliminar(id);
    }

}
