package com.eduardo.backend.userapp.backend_userapp.repositories;

import org.springframework.data.repository.CrudRepository;

import com.eduardo.backend.userapp.backend_userapp.models.entities.User;

public interface UserRepository extends CrudRepository<User,String>{

}
