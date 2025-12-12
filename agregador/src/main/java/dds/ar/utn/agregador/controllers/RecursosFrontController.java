package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.outputs.*;
import dds.ar.utn.agregador.services.recursos.IRecursosService;
import dds.ar.utn.agregador.services.recursos.impl.RecursosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RecursosFrontController {

    @Autowired
    private IRecursosService recursosService;
    //NO PROTEGER
    @GetMapping("/categorias")
    public CategoriasDTO pedirCategorias() {
        return recursosService.getCategorias();
    }
    //NO PROTEGER
    @GetMapping("/fuentes")
    public ListaFuentesDTO pedirFuentes() {
        return recursosService.getFuentes();
    }
    //NO PROTEGER
    @GetMapping("/origenes")
    public OrigenesDTO pedirOrigenes() {
        return recursosService.getOrigenes();
    }

}
