package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.NavegarColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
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

    @GetMapping("/{handle}")
    public ColeccionOutputDTO findByHandle(@PathVariable String handle) {
        return coleccionService.findByHandle(handle);
    }

    @PutMapping()
    public ColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO, @RequestBody ICriterioInputDTO...criteriosInputDTO) {
        return coleccionService.crear(coleccionInputDTO,criteriosInputDTO);
    }

    @DeleteMapping("/{handle}")
    public void eliminarColeccion(@PathVariable String handle) {
        coleccionService.eliminar(handle);
    }

    @GetMapping("/{handle}/hechos")
    public List<HechoOutputDTO> navegarColeccion(@PathVariable String handle, @RequestBody NavegarColeccionInputDTO navegarColeccionInputDTO) {
        return coleccionService.navegarColeccion(handle, navegarColeccionInputDTO.getModoDeNavegacion(), navegarColeccionInputDTO.getCriterios());
    }

    @PatchMapping("/{handle}/criterios")
    public void establecerCriterios(@PathVariable String handle,@RequestBody ICriterioInputDTO... criteriosInputDTO) {
        coleccionService.establecerCriteriosDePertenencia(handle,criteriosInputDTO);
    }

    @PostMapping ("/{handle}/consensos/{idConsenso}")
    public void agregarConsenso(@PathVariable String handle, @PathVariable String idConsenso) {
        coleccionService.agregarConsenso(handle,idConsenso);
    }

    @DeleteMapping("/{handle}/consensos/{idConsenso}")
    public void quitarConsenso(@PathVariable String handle,@PathVariable String idConsenso) {
        coleccionService.quitarConsenso(handle,idConsenso);
    }

    @PostMapping ("/{handle}/consensos/{idOrigen}")
    public void agregarOrigen(@PathVariable String handle, @PathVariable String idOrigen) {
        coleccionService.agregarOrigen(handle,idOrigen);
    }

    @DeleteMapping("/{handle}/consensos/{idOrigen}")
    public void quitarOrigen(@PathVariable String handle,@PathVariable String idOrigen) {
        coleccionService.quitarOrigen(handle,idOrigen);
    }
}
