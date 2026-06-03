package com.eduardo.backend.userapp.backend_userapp.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.backend.userapp.backend_userapp.dto.AuthRequest;
import com.eduardo.backend.userapp.backend_userapp.models.entities.User;
import com.eduardo.backend.userapp.backend_userapp.repositories.UserRepository;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository repository;
    @Override
    @Transactional
    public Optional<User> telegramIdVerification(AuthRequest auth) {
        return repository.findById(auth.getNumeroTelefono());

    }
    
}
