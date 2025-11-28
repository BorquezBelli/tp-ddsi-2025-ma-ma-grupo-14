package dds.ar.utn.controllers;

import dds.ar.utn.service.IEstadisticasService;
import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.io.*;
import java.nio.file.*;

@RestController
@RequestMapping("/estadisticas")
public class estadisticasController {
    private final IEstadisticasService estadisticasService;

    public estadisticasController(IEstadisticasService estadisticasService) { this.estadisticasService = estadisticasService; }

    @GetMapping("/top-provincia-coleccion/{coleccionId}")
    public ResponseEntity<String> provinciaConMasHechosDe(@PathVariable String coleccionId){
        String respuesta = estadisticasService.buscarProvinciaConMasHechosDeColeccion(coleccionId);
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/top-categoria")
    public ResponseEntity<String> categoriaConMasHechos(){
        String respuesta = estadisticasService.buscarCategoriaConMasHechos();
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/top-provincia-categoria/{categoria}")
    public ResponseEntity<String> provinciaConMasHechosDeCategoria(@PathVariable String categoria){
        String respuesta = estadisticasService.buscarProvinciaConMasHechosDeCategoria(categoria);
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/top-hora-hechos-categoria/{categoria}")
    public ResponseEntity<String> horaConMasHechosDeCategoria(@PathVariable String categoria){
        String respuesta = estadisticasService.buscarHoraConMasHechosDeCategoria(categoria);
        return ResponseEntity.ok(respuesta);
    }

    //Aca tal vez podria devolver simplemente un Int, despues lo veo bien. Porq en el futuro pueden llegar a pedir mas cosas.
    @GetMapping("/cantidad-solicitudes-spam")
    public ResponseEntity<String> cantidadSolicitudesEliminacionSpam(){
        String respuesta = estadisticasService.buscarCantidadDeSolicitudesDeEliminacionSpam();
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping(value = "/generar-csv", produces = "text/csv")
    public ResponseEntity<Resource> generarArchivoCSV() {
        try {
            String rutaArchivo = estadisticasService.generarArchivoCSV();
            File file = new File(rutaArchivo);
            Path path = file.toPath();
            Resource resource = new UrlResource(path.toUri());
            if (resource.exists() && resource.isReadable()) {
                String nombreArchivo = file.getName();
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType("text/csv"))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nombreArchivo + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
