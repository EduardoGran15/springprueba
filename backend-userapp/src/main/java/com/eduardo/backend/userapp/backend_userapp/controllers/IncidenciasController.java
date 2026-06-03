package com.eduardo.backend.userapp.backend_userapp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.backend.userapp.backend_userapp.dto.CorrimientoRequest;
import com.eduardo.backend.userapp.backend_userapp.dto.ReposicionRequest;
import com.eduardo.backend.userapp.backend_userapp.models.entities.FechaReposicion;
import com.eduardo.backend.userapp.backend_userapp.models.entities.Incidencias;
import com.eduardo.backend.userapp.backend_userapp.services.FechaReposicionService;
import com.eduardo.backend.userapp.backend_userapp.services.IncidenciasService;
import com.eduardo.backend.userapp.backend_userapp.services.UserService;


@RestController
@CrossOrigin
@RequestMapping("/incidencias")
public class IncidenciasController {
    @Autowired
    private IncidenciasService service;
    @Autowired
    private UserService userService; 
    @Autowired
    private FechaReposicionService fechsService;
    @PutMapping("/save/corrimiento")
    public ResponseEntity<?> saveCorrimiento(@RequestBody CorrimientoRequest incidencia) {
        Incidencias incidencias = new Incidencias();
        incidencias.setFechaIncidencia(incidencia.getFechaIncidencia());
        incidencias.setTipo("Corrimiento");
        incidencias.setNumeroTarjeta((long)userService.getEmployeeNumber(incidencia.getUsername()));
        
        service.save(incidencias);
   return ResponseEntity.ok("Incidencia Registrada");
    }
    @PutMapping("/save/reposicion")
    public ResponseEntity<?> saveReposicion(@RequestBody ReposicionRequest incidencia ){
        Incidencias incidencias = new Incidencias();
        incidencias.setFechaIncidencia(incidencia.getFechaIncidencia());
        incidencias.setTipo("Reposicion");
        incidencias.setNumeroTarjeta((long)userService.getEmployeeNumber(incidencia.getUsername()));
        incidencias.setHorasAdeudo(incidencia.getHorasFalta());
       
        int tamnio= incidencia.getFechasReposicion().size();

        service.save(incidencias);
       
        for(int i=0;i<tamnio;i++){
           FechaReposicion data = new FechaReposicion();
            data.setIdReposicion((long)incidencias.getIdIncidencia());
            data.setFechaPagoReposicion(incidencia.getFechasReposicion().get(i).getFecha());
            data.setHorasReposicion(Integer.parseInt(incidencia.getFechasReposicion().get(i).getValor()));
           
          fechsService.save(data);
         
        }
  

        return ResponseEntity.ok("Incidencia Registrada");
        
    }

    
}
