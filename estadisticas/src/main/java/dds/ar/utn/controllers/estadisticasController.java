package dds.ar.utn.controllers;

import dds.ar.utn.service.IEstadisticasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estadisticas")
public class estadisticasController {
    private final IEstadisticasService estadisticasService;

    public estadisticasController(IEstadisticasService estadisticasService) { this.estadisticasService = estadisticasService; }

    @GetMapping("/top-provincia-coleccion/{coleccionId}")
    public ResponseEntity<String> provinciaConMasHechosDe(@PathVariable String id){
        String respuesta = estadisticasService.buscarProvinciaConMasHechosDeColeccion(id);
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
}
