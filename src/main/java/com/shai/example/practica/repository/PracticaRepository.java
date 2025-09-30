package com.shai.example.practica.repository;


import com.shai.example.practica.model.practicaModel;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PracticaRepository extends ReactiveCrudRepository<practicaModel,Long > {
}
