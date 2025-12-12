package dds.ar.utn.dinamica.controllers;


import dds.ar.utn.dinamica.models.dtos.externals.input.ConsensoDTO;
import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.EvaluacionDeSolicitudDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudListadaOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudOutputDTO;
import dds.ar.utn.dinamica.models.entities.SolicitudDeEdicion;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechoController {

    @Autowired
    private IHechoService hechoService;

    @GetMapping()
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return hechoService.findAllAgregador();
    }

    @GetMapping("/actualizables") //antes decía "modificados"
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        return hechoService.findAllAgregadorModificados();
    }

    @DeleteMapping("/{id}")
    public void softDelete(@PathVariable Long id) {
        hechoService.softDelete(id);
    }

    @PostMapping("/consenso")
    public Boolean estaConsensuado(@RequestBody ConsensoDTO consensoDTO) {
        return hechoService.estaConsensuado(consensoDTO);
    }

    @GetMapping("/{id}")
    public HechoOutputExternalDTO findByIdAgregador(@PathVariable Long id) { //en realidad el agregador nunca pide un hecho con un id especifico
        return hechoService.findByIdAgregador(id);
    }

    // todos arriba de este decían antes "agregador/"

    @GetMapping("/admin")
    public List<HechoOutputDTO> findAllAdmin() {
        return hechoService.findAllAdmin();
    } //estos no sé para qué sirven

    @GetMapping("/admin/{id}")
    public HechoOutputDTO findByIdAdmin(@PathVariable Long id) { //estos tampoco sé para qué sirven
        return hechoService.findByIdAdmin(id);
    }

    @PostMapping("/contribuyente/crear")
    public HechoOutputDTO create(@RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.create(hechoInputDTO);
    }

    @PatchMapping("/contribuyente/modificar/{id}")
    public SolicitudOutputDTO solicitarModificacion(@PathVariable Long id, @RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.solicitarEdicion(id, hechoInputDTO);
    }

    @GetMapping("/admin/solicitudesDeEdicion")
    public List<SolicitudListadaOutputDTO> findAllSolicitudesEdicion() {
        return hechoService.findAllSolicitudesEdicion();
    }

    @GetMapping("/admin/solicitudesDeEdicion/{id}")
    public SolicitudOutputDTO verSolicitud(@PathVariable Long id) {
        return hechoService.findSolicitud(id);
    }

    @PatchMapping("/admin/solicitudesDeEdicion/{id}")
    public Void update(@PathVariable Long id, @RequestBody EvaluacionDeSolicitudDTO evaluacion) {
        hechoService.update(id, evaluacion);
        return null;
    }

    @GetMapping("/contribuyente/{id}")
    public List<HechoOutputDTO> findAllByContribuyenteId(@PathVariable Long id) {
        return hechoService.findAllByContribuyenteId(id);
    }
}