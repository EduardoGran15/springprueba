package com.eduardo.backend.userapp.backend_userapp.controllers;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.backend.userapp.backend_userapp.dto.AdminDownloadRequest;
import com.eduardo.backend.userapp.backend_userapp.dto.AdminLogRequest;
import com.eduardo.backend.userapp.backend_userapp.dto.AdminLogResponse;
import com.eduardo.backend.userapp.backend_userapp.dto.DataCorrimiento;
import com.eduardo.backend.userapp.backend_userapp.dto.DataReposicion;
import com.eduardo.backend.userapp.backend_userapp.dto.FechaReposicionData;
import com.eduardo.backend.userapp.backend_userapp.models.entities.Admin;
import com.eduardo.backend.userapp.backend_userapp.models.entities.FechaReposicion;
import com.eduardo.backend.userapp.backend_userapp.models.entities.Incidencias;
import com.eduardo.backend.userapp.backend_userapp.models.entities.User;
import com.eduardo.backend.userapp.backend_userapp.services.AdminService;
import com.eduardo.backend.userapp.backend_userapp.services.ExcelService;
import com.eduardo.backend.userapp.backend_userapp.services.FechaReposicionService;
import com.eduardo.backend.userapp.backend_userapp.services.IncidenciasService;
import com.eduardo.backend.userapp.backend_userapp.services.JwtService;
import com.eduardo.backend.userapp.backend_userapp.services.UserService;

@RestController

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private IncidenciasService incidenciasService;
    @Autowired
    private UserService userService; 
    @Autowired
    private FechaReposicionService fechsService;
    @Autowired
    private AdminService adminService;
    @Autowired
    private ExcelService xlsxService;
    @PostMapping("/login")
    public ResponseEntity<?> verificar(@RequestBody AdminLogRequest log) {
        List<Admin> aux =adminService.findAll();
        for (Admin user2 : aux) {
            if(user2.getNombreUsuario().equalsIgnoreCase(log.getUsername()) && user2.getContrasenaUsuario().equalsIgnoreCase(log.getPassword())){
                 String finalJwt = jwtService.generateToken(user2.getNombreUsuario());
                return ResponseEntity.ok(new AdminLogResponse(finalJwt,user2.getDepto()));
            }
        }
        return ResponseEntity.notFound().build();
    }
    @PostMapping("/download")
    public ResponseEntity<?> downloadXLSX(@RequestBody AdminDownloadRequest adminR) {
        List<DataReposicion> datosReposicion = new ArrayList<>();
        List<DataCorrimiento> datosCorrimiento = new ArrayList<>();
        List<Incidencias> incidenciasQuincena = new ArrayList<>();
        System.out.println("departamento: "+adminR.getDepto());
        String aux="PrimerMitad";
        
        if(aux.equalsIgnoreCase("PrimerMitad")){
        incidenciasQuincena = incidenciasService.findByFirstHalftMonth();}
           if(aux.equalsIgnoreCase("SegundaMitad")){
        incidenciasQuincena = incidenciasService.findBySecondtHalftMonth();}
        List<User> auxUsers=userService.findAll();
        List<FechaReposicion> auxFechas=fechsService.findAll();
         int i=0;
        for (User usuarios : auxUsers) {
            //System.out.println("Fechas:  "+ incidenciasQuincena.get(i).getTipo());
            for (Incidencias inciden : incidenciasQuincena) {
                
                 if(usuarios.getNumeroEmpleado()==inciden.getNumeroTarjeta() && inciden.getTipo().equalsIgnoreCase("Reposicion") && usuarios.getDepto().equalsIgnoreCase(adminR.getDepto())){
                DataReposicion dataR=new DataReposicion();
                dataR.setNoTarjeta(usuarios.getNumeroEmpleado());
                dataR.setNombreDocente(usuarios.getNombre());
                dataR.setTipoIncidencia(inciden.getTipo());
                dataR.setFechaIncidencia(inciden.getFechaIncidencia());
                dataR.setHorasAdeudo(inciden.getHorasAdeudo());
                List<FechaReposicionData> aux3=new ArrayList<>();
             
                for (FechaReposicion fecha : auxFechas) {
                    
                    if(inciden.getIdIncidencia()==fecha.getIdReposicion()){
                        FechaReposicionData fechRepData= new FechaReposicionData();
                        fechRepData.setFecha(fecha.getFechaPagoReposicion());
                        fechRepData.setValor(fecha.getHorasReposicion()+"");
                        aux3.add(fechRepData);
                    }
                }
                dataR.setFechasReposicion(aux3);
                datosReposicion.add(dataR);
                
                
            }
   
                if(usuarios.getNumeroEmpleado()==inciden.getNumeroTarjeta() && inciden.getTipo().equalsIgnoreCase("Corrimiento") && usuarios.getDepto().equalsIgnoreCase(adminR.getDepto())){
                   
                    DataCorrimiento dataC=new DataCorrimiento();
                       
                dataC.setNoTarjeta(usuarios.getNumeroEmpleado());
                dataC.setNombreDocente(usuarios.getNombre());
                dataC.setTipoIncidencia(inciden.getTipo());
                dataC.setFechaIncidencia(inciden.getFechaIncidencia());
                datosCorrimiento.add(dataC);
                
                
            }
            }
        
     
        
        }
           ByteArrayInputStream in= xlsxService.exportDataToExcel(datosCorrimiento,datosReposicion);

        
        String nombreArchivo = "reporte_usuarios.xlsx";
    
    

    HttpHeaders headers = new HttpHeaders();
    // Esta línea es clave para activar la descarga en el navegador
    headers.add("Content-Disposition", "attachment; filename=" + nombreArchivo);

    return ResponseEntity
            .ok()
            .headers(headers)
            .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
            .body(new InputStreamResource(in));


        
    }
    
    }
