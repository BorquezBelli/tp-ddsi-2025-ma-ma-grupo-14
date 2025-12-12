package dds.ar.utn.estatica.controllers;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.services.IHechosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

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
        Integer resultado = this.hechosService.cargarArchivoCSV(archivo);
        if (resultado == 0) {
            return ResponseEntity.ok("Archivo subido correctamente.");
        }
        else {
            return ResponseEntity.status(500).body("Error de lectura del archivo.");
        }
    }

    @PostMapping("/consenso")
    public Boolean consensuarHecho(@RequestBody HechoInputDTO hechoConsenso){
        return this.hechosService.evaluarConsenso(hechoConsenso);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/prueba-token")
    public ResponseEntity<String> pruebaToken() {
        return ResponseEntity.ok("token probado");
    }

}
