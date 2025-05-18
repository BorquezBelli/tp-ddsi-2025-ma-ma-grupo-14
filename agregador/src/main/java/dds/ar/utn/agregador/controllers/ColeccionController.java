package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CondicionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colecciones")
public class ColeccionController {

    @Autowired
    private IColeccionService coleccionService;

    //se puede tener un seeder de colecciones

    @GetMapping
    public List<ColeccionOutputDTO> mostrarColecciones() {
        return coleccionService.findAll();
    }

    @GetMapping("/{id}")
    public ColeccionOutputDTO findById(@PathVariable String id) {
        return coleccionService.findById(id);
    }

    @PutMapping()
    public ColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO) {
        return coleccionService.crear(coleccionInputDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id) {
        coleccionService.eliminar(id);
    }

    @GetMapping("/{id}/hechos")
    public List<HechoOutputDTO> navegarColeccion(@PathVariable String id,@RequestBody CondicionInputDTO... condicionesInputDTO) {
        return coleccionService.navegarColeccion(id, condicionesInputDTO);
    }

    @PatchMapping("/{id}/criterio")
    public void establecerCriterio(@PathVariable String id,@RequestBody CondicionInputDTO... condicionesInputDTO) {
        coleccionService.establecerCriterioDePertenencia(id,condicionesInputDTO);
    }
}
