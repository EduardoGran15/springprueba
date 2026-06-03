package com.eduardo.backend.userapp.backend_userapp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.backend.userapp.backend_userapp.models.entities.User;
import com.eduardo.backend.userapp.backend_userapp.repositories.UserRepository;
@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository repository;
    @Override
    @Transactional(readOnly=true)
    public List<User> findAll() {
   
        return (List<User>) repository.findAll();
    }

    @Override
    @Transactional(readOnly=true)
    public Optional<User> findById(String id) {
  
        return repository.findById(id);
    }

    @Override
    @Transactional
    public void remove(String id) {
        repository.deleteById(id);
        
    }

    @Override
    @Transactional
    public User save(User user) {
      
        return repository.save(user);
    }
    @Override
    @Transactional
    public Optional<User> updateTelegramId (String idTel,String phone) {
        List<User> aux1= this.findAll();
        User usuarioTelegramId = null;
    
        for (User user : aux1) {
            if(user.getTelefono().equalsIgnoreCase(phone)){
                usuarioTelegramId=user;
                usuarioTelegramId.setTelegramId(idTel);
                System.out.println("GET REALIZADO");
                usuarioTelegramId= this.save(usuarioTelegramId);
                System.out.println("GUARDADO DE ARCHIVOS");

            }
        }
       
  
        return Optional.ofNullable(usuarioTelegramId);
    }
    @Override
    @Transactional
    public Optional<User> findByPhone(String id){
            List<User> User = this.findAll();
            User aux = null;
            boolean aux2=false;
            for (User user2 : User) {
                if(user2.getTelefono().equalsIgnoreCase(id)){
                    aux=user2;
                    aux2=true;
                }
            }
            if(aux2==true){
                return Optional.ofNullable(aux);
            }else{
                return Optional.empty();
            }
     
        
    }
    @Override
    @Transactional
    public int getEmployeeNumber(String id){
        List<User> User = this.findAll();
        for (User user2 : User) {
            if(user2.getNombreUsuario().equalsIgnoreCase(id)){
                return user2.getNumeroEmpleado();
            }
        }
        return 404;
    }


}
