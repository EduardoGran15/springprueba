package com.eduardo.backend.userapp.backend_userapp.services;
import java.util.Optional;

import com.eduardo.backend.userapp.backend_userapp.dto.AuthRequest;
import com.eduardo.backend.userapp.backend_userapp.models.entities.User;



public interface  AuthService {
    Optional<User> telegramIdVerification(AuthRequest auth);
    
}
