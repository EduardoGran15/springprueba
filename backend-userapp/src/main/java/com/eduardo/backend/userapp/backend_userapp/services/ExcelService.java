package com.eduardo.backend.userapp.backend_userapp.services;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.eduardo.backend.userapp.backend_userapp.dto.DataCorrimiento;
import com.eduardo.backend.userapp.backend_userapp.dto.DataReposicion;
import com.eduardo.backend.userapp.backend_userapp.dto.FechaReposicionData;


@Service
public class ExcelService {
 
    public ByteArrayInputStream exportDataToExcel(List<DataCorrimiento> dataC,List<DataReposicion> dataR)  {
        try (Workbook workbook = new XSSFWorkbook(); 
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet("Reporte");

            // Crear encabezados
            Row headerRow = sheet.createRow(0);
            String[] headers = {"No", "Nombre", "Tipo","FechaIncidencia","Horas de Adeudo","Fecha de reposion ","Horas" };
            
            for (int iHeaders=0; iHeaders < headers.length; iHeaders++) {
                headerRow.createCell(iHeaders).setCellValue(headers[iHeaders]);
            }
         

            // Llenar datos de la DB
            int rowIdx = 1;
            for (DataReposicion item : dataR) {
                
                System.out.println("Numero de fechas usadas:"+item.getFechasReposicion().size()+"");
                for (FechaReposicionData fechas  : item.getFechasReposicion()) {
                    Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(item.getNoTarjeta());
                row.createCell(1).setCellValue(item.getNombreDocente());
                row.createCell(2).setCellValue(item.getTipoIncidencia());
                row.createCell(3).setCellValue(item.getFechaIncidencia());
                
                row.createCell(4).setCellValue(item.getHorasAdeudo());
                row.createCell(5).setCellValue(fechas.getFecha());
                row.createCell(6).setCellValue(Integer.parseInt(fechas.getValor()));
                System.out.println("Fecha xlsx: "+ fechas.getFecha());
                                System.out.println("valor xlsx: "+ fechas.getValor());

                }
           
       
                

            }
             for (DataCorrimiento item: dataC) {
        Row row = sheet.createRow(rowIdx++);
              row.createCell(0).setCellValue(item.getNoTarjeta());
                row.createCell(1).setCellValue(item.getNombreDocente());
                row.createCell(2).setCellValue(item.getTipoIncidencia());
                row.createCell(3).setCellValue(item.getFechaIncidencia());
   
    }


            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (java.io.IOException ex) {
            System.getLogger(ExcelService.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
      
    }
    


    
}
