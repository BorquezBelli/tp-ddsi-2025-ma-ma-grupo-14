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

    @GetMapping("/categorias")
    public CategoriasDTO pedirCategorias() {
        return recursosService.getCategorias();
    }

    /*
    @GetMapping("/provincias")
    public ProvinciasDTO pedirProvincias() {
        return recursosService.getProvincias();
    }

    @GetMapping("/municipios")
    public MunicipiosDTO pedirMunicipios() {
        return recursosService.getMunicipios();
    }

    @GetMapping("/ciudades")
    public CiudadesDTO pedirCiudades() {
        return recursosService.getCiudades();
    }
    */
    @GetMapping("/fuentes")
    public ListaFuentesDTO pedirFuentes() {
        return recursosService.getFuentes();
    }

    @GetMapping("/origenes")
    public OrigenesDTO pedirOrigenes() {
        return recursosService.getOrigenes();
    }

}
