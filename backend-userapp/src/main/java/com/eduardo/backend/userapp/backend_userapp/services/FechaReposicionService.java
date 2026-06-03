package com.eduardo.backend.userapp.backend_userapp.services;
import java.util.List;
import java.util.Optional;
import com.eduardo.backend.userapp.backend_userapp.models.entities.FechaReposicion;


public interface  FechaReposicionService {
    List<FechaReposicion> findAll();
    Optional<FechaReposicion> findById(long id);
    FechaReposicion save(FechaReposicion user);
    void remove(long id);
}
