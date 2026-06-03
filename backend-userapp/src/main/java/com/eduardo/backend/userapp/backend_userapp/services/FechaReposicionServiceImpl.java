package com.eduardo.backend.userapp.backend_userapp.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;
import com.eduardo.backend.userapp.backend_userapp.models.entities.FechaReposicion;
import com.eduardo.backend.userapp.backend_userapp.repositories.FechaReposicionRepository;
@Service
public class FechaReposicionServiceImpl implements FechaReposicionService {
    @Autowired
    private FechaReposicionRepository repository;
    @Override
    @Transactional(readOnly=true)
    public List<FechaReposicion> findAll(){
        return (List<FechaReposicion>) repository.findAll();

    }
    @Override
    @Transactional(readOnly=true)
    public Optional<FechaReposicion> findById(long id){
        return repository.findById(id);
    }
    @Override
    @Transactional
    public FechaReposicion save(FechaReposicion user){
            return repository.save(user);

    }
    @Override
    @Transactional  
    public void remove(long id){
        
    }
}
