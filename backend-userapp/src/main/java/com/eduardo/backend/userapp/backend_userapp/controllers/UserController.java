package com.eduardo.backend.userapp.backend_userapp.controllers;

import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.backend.userapp.backend_userapp.dto.AuthResponse;
import com.eduardo.backend.userapp.backend_userapp.dto.LinkRequest;
import com.eduardo.backend.userapp.backend_userapp.dto.LinkingResponse;
import com.eduardo.backend.userapp.backend_userapp.dto.LoginRequest;
import com.eduardo.backend.userapp.backend_userapp.models.entities.User;
import com.eduardo.backend.userapp.backend_userapp.services.CacheService;
import com.eduardo.backend.userapp.backend_userapp.services.JwtService;
import com.eduardo.backend.userapp.backend_userapp.services.UserService;


@RestController
@CrossOrigin(origins = "http://localhost:5173") 
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService service;
    @Autowired
    private CacheService cacheService;
    @Autowired
    private JwtService jwtService;
    @GetMapping
    
    public List<User> list(){
        return service.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> show(@PathVariable String id){
        Optional<User> userOptionl = service.findById(id);
        if(userOptionl.isPresent()){
            return ResponseEntity.ok(userOptionl.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody User user) {
        System.out.println(user.getNombre());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));
    }
   @PostMapping("/api/internal/link")
public ResponseEntity<?> confirmLinking(@RequestBody LinkRequest req) {
    // 1. Buscar el token en Redis
    System.out.println("telegramId: "+req.getTelegramId());
    System.out.println("phoneUser:"+req.getUsrphone());
    Long userId = cacheService.get(req.getToken());
    
    if (userId != null) {
       
        
        // Generar el JWT definitivo
        String finalJwt = jwtService.generateToken(userId.toString());
        
        // Borrar el token temporal para que no se use dos veces
        cacheService.delete(req.getToken());
        Optional<User> consultUserIdTelegram = service.findByPhone(req.getUsrphone());
        if(consultUserIdTelegram.isPresent()){
            System.out.println("IF 1");
        Optional<User> userIdTelegram= service.updateTelegramId(req.getTelegramId(),req.getUsrphone());
        if(userIdTelegram.isPresent()){
                      System.out.println("IF 2");
                List<User> aux = service.findAll();
                for (User user : aux) {
                    if(user.getTelefono().equalsIgnoreCase(req.getUsrphone())){
             return ResponseEntity.ok(new AuthResponse(finalJwt,user.getNombreUsuario()));

                    }
                }
               // System.out.println("Nombre usuario:"+service.findAllById(req.getTelegramId()).get(0).getNombreUsuario());
        
     
    }
    }else{
                 List<User> aux = service.findAll();
                for (User user : aux) {
                    if(user.getTelefono().equalsIgnoreCase(req.getTelegramId())){
             return ResponseEntity.ok(new AuthResponse(finalJwt,user.getNombreUsuario()));

                    }
                }

    }

        
    }

    return ResponseEntity.status(404).build();
}
    @PostMapping("/api/verification")
    public ResponseEntity<?> confirmPhone(@RequestBody String phoneN){
        Optional<User> userFind = service.findById(phoneN);
               if(userFind.isPresent()){
                List<User> aux;
                aux=service.findAll();
                for (User find : aux) {
                    if(find.getTelefono().equalsIgnoreCase(phoneN)){
                            return ResponseEntity.ok("Numero correcto");
                    }
                }
            
        }
        return ResponseEntity.notFound().build();

    }
@PostMapping("/api/idtelegram/verification")
public ResponseEntity<?> postMethodName(@RequestBody String telegramId) {
    Optional<User> userFindIdTel = service.findById(telegramId);
    if(userFindIdTel.isEmpty()){
        return ResponseEntity.ok("Id telegram sin registrar");
    }
    
    return ResponseEntity.ok("Id telegram registrado previamente");
}

    
    
    @PostMapping("/login")
    public ResponseEntity<?> verificar(@RequestBody LoginRequest log) {
        List<User> aux =service.findAll();
        for (User user2 : aux) {
            if(user2.getNombreUsuario().equalsIgnoreCase(log.getUsername()) && user2.getContrasenaUsuario().equalsIgnoreCase(log.getPassword()) && user2.getTelefono().equalsIgnoreCase(log.getPhone())){
                    // 2. Generar token temporal de vinculación
        String linkingToken = UUID.randomUUID().toString();
        
        // 3. Guardar en caché (Redis) vinculando Token -> UsuarioID
        cacheService.save(linkingToken, user2.getId(), Duration.ofMinutes(5));
        
        // 4. Retornar el token para el QR
        return ResponseEntity.ok(new LinkingResponse(linkingToken,log.getPhone()));
            }
        }
        return ResponseEntity.notFound().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> Undate(@RequestBody User user, @PathVariable String id) {
        Optional<User> o = service.findById(id);
        if(o.isPresent()){
            User userDB =o.orElseThrow();
            userDB.setNombre(user.getNombre());
            userDB.setTelefono(user.getTelefono());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));

        }        
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable String id){
        Optional<User> o =service.findById(id);
        if(o.isPresent()){
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
}
