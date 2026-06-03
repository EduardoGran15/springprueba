package com.eduardo.backend.userapp.backend_userapp.services;
import java.util.List;
import java.util.Optional;

import com.eduardo.backend.userapp.backend_userapp.models.entities.Admin;
public interface  AdminService {
List<Admin> findAll();
Optional<Admin> findById(String id);
}
