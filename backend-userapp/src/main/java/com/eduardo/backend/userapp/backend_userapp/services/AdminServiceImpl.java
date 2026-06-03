package com.eduardo.backend.userapp.backend_userapp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.eduardo.backend.userapp.backend_userapp.models.entities.Admin;
import com.eduardo.backend.userapp.backend_userapp.repositories.AdminRepository;

@Service
public class AdminServiceImpl implements  AdminService{
   @Autowired
    private AdminRepository repository;
    @Override
    @Transactional(readOnly=true)
    public List<Admin> findAll() {
   
        return (List<Admin>) repository.findAll();
    }
       @Override
    @Transactional(readOnly=true)
    public Optional<Admin> findById(String id) {
        return repository.findById(id);
    }
}
