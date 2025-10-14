package dds.ar.utn.estatica.controllers;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechosController {
    @Autowired
    private IHechosService hechosService;

    @Autowired
    private ISeederService seederService;

    @GetMapping
    public List<HechoOutputDTO> buscarTodosLosHechos() {
        return this.hechosService.buscarTodos();
    }

    @GetMapping("/{id}")
    public HechoOutputDTO obtenerHecho(@PathVariable Long id) {
        return this.hechosService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void removerHechos(@PathVariable Long id) {
        this.hechosService.eliminar(id);
    }

    @GetMapping("/inicializar")
    public Boolean inicializar() throws IOException {
        this.seederService.inicializar();
        return true;
    }
    @PostMapping("/subir-csv")
    public ResponseEntity<String> handleFileUpload(@RequestParam("file") MultipartFile archivo) {
        Integer resultado = this.hechosService.cargarArchivoCSV(archivo);
        if (resultado == 0) {
            return ResponseEntity.ok("Archivo subido correctamente.");
        }
        else {
            return ResponseEntity.status(500).body("Error de lectura del archivo.");
        }
    }

}
