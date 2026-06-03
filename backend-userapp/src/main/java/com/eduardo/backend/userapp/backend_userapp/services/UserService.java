package com.eduardo.backend.userapp.backend_userapp.services;

import java.util.List;
import java.util.Optional;

import com.eduardo.backend.userapp.backend_userapp.models.entities.User;

public interface UserService {
List<User> findAll();
Optional<User> findById(String id);
User save(User user);
void remove(String id);
Optional<User> updateTelegramId(String id,String phone);
Optional<User> findByPhone(String id);
int getEmployeeNumber(String id);
}
