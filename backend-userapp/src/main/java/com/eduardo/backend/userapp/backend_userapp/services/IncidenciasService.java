package com.eduardo.backend.userapp.backend_userapp.services;

import java.util.List;
import java.util.Optional;

import com.eduardo.backend.userapp.backend_userapp.models.entities.Incidencias;
public interface  IncidenciasService {
    List<Incidencias> findAll();
    Optional<Incidencias> findById(long id);
    Incidencias save(Incidencias user);
    void remove(long id);
    List<Incidencias> findByFirstHalftMonth();
    List<Incidencias> findBySecondtHalftMonth();
}
