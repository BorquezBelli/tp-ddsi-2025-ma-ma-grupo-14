package dds.ar.utn.estatica.controllers;

import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
}
