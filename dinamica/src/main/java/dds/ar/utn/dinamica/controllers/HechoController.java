package dds.ar.utn.dinamica.controllers;


import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechoController {

    @Autowired
    private IHechoService hechoService;

    @GetMapping("/agregador")
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return hechoService.findAllAgregador();
    }

    @GetMapping("/agregador/modificados")
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        return hechoService.findAllAgregadorModificados();
    }

    @PatchMapping("/agregador/eliminar/{id}")
    public void softDelete(@PathVariable Long id) {
        hechoService.softDelete(id);
    }

    @PostMapping("/agregador/consensuado")
    public Boolean estaConsensuado(@RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.estaConsensuado(hechoInputDTO);
    }

    @GetMapping("/agregador/{id}")
    public HechoOutputExternalDTO findByIdAgregador(@PathVariable Long id) {
        return hechoService.findByIdAgregador(id);
    }

    @GetMapping("/admin")
    public List<HechoOutputDTO> findAllAdmin() {
        return hechoService.findAllAdmin();
    }

    @GetMapping("/admin/{id}")
    public HechoOutputDTO findByIdAdmin(@PathVariable Long id) {
        return hechoService.findByIdAdmin(id);
    }

    @PostMapping("/crear")
    public HechoOutputDTO create(@RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.create(hechoInputDTO);
    }

    @PatchMapping("/modificar/{id}")
    public HechoOutputDTO update(@PathVariable Long id, @RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.update(id, hechoInputDTO);
    }

    @GetMapping("/contribuyente/{id}")
    public List<HechoOutputDTO> findAllByContribuyenteId(@PathVariable Long id) {
        return hechoService.findAllByContribuyenteId(id);
    }
}