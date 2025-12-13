package dds.ar.utn.estatica.controllers;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.services.IHechosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

@RestController
@RequestMapping("/api/hechos")
public class HechosController {
    @Autowired
    private IHechosService hechosService;

    @GetMapping("/actualizables")
    public List<HechoOutputDTO> buscarTodosLosHechos() {
        return this.hechosService.buscarTodos();
    }

    @GetMapping("/{id}")
    public HechoOutputDTO obtenerHecho(@PathVariable String id) {
        return this.hechosService.buscarPorId(id);
    } //este en realidad no se va a usar creo

    @DeleteMapping("/{id}")
    public void removerHechos(@PathVariable String id) {
        this.hechosService.eliminar(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/subir-csv")
    public ResponseEntity<String> handleFileUpload(@RequestParam("file") MultipartFile archivo) {
        Integer cuenta = 0;
        String extension = archivo.getOriginalFilename().substring(archivo.getOriginalFilename().lastIndexOf('.'));
        try (Scanner scanner = new Scanner(archivo.getInputStream())) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                cuenta++;
            }
        } catch (IOException e) { e.printStackTrace(); }
        if (cuenta >= 10000 && extension.equalsIgnoreCase(".csv")) {
            new Thread(new Runnable() {
                public void run() {
                    Integer resultado = hechosService.cargarArchivoCSV(archivo);
                }
            }).start();
            return ResponseEntity.ok("Peticion aceptada.");
            }
        else{
            return ResponseEntity.status(500).body("Error de lectura del archivo.");
        }
    }


    @PostMapping("/consenso")
    public Boolean consensuarHecho(@RequestBody HechoInputDTO hechoConsenso){
        return this.hechosService.evaluarConsenso(hechoConsenso);
    }

}
