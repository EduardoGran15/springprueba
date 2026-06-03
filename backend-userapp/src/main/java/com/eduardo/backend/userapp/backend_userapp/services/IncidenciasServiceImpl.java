package com.eduardo.backend.userapp.backend_userapp.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.backend.userapp.backend_userapp.models.entities.Incidencias;
import com.eduardo.backend.userapp.backend_userapp.repositories.IncidenciasRepository;

@Service
public class IncidenciasServiceImpl implements IncidenciasService {
    @Autowired
    private IncidenciasRepository repository;
    @Override
    @Transactional(readOnly=true)
    public List<Incidencias> findAll(){
        return (List<Incidencias>) repository.findAll();
    }
    @Override
    @Transactional(readOnly=true)
    public Optional<Incidencias> findById(long id){
        return repository.findById(id);
    }
    @Override
    @Transactional
    public Incidencias save(Incidencias user){
            return repository.save(user);
    }
    
    @Override
    @Transactional  
    public void remove(long id){
         repository.deleteById(id);
    }
    @Override
    @Transactional
    public List<Incidencias> findByFirstHalftMonth(){
   
        List<Incidencias> incidencia = this.findAll();
        List<Incidencias> filtradas=new ArrayList<>();
        

    for (Incidencias aux : incidencia) {
        if(aux.getFechaIncidencia().getDayOfMonth()<=15){
        System.out.println("Fechas:  "+ aux.getTipo());

            filtradas.add(aux);
        }
    

}
return filtradas;

}
@Override
@Transactional
public List<Incidencias> findBySecondtHalftMonth(){
        List<Incidencias> incidencia = this.findAll();
        List<Incidencias> filtradas=new ArrayList<>();
        System.out.println("Ok desde second");
        System.out.println(LocalDate.now().getDayOfMonth());
    for (Incidencias aux : incidencia) {
        System.out.println("Fechas:  "+ aux.getFechaIncidencia().getDayOfMonth());
        if(aux.getFechaIncidencia().getDayOfMonth()>15){
            System.out.println("Ok desde condicion");
            filtradas.add(aux);
        }
    

}
return filtradas;
}

    

}
