package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/administrativa/solicitudesDeEliminacion")
public class SolicitudDeEliminacionControllerAdministrativo {

    @Autowired
    private ISolicitudDeEliminacionService solicitudDeEliminacionService;

    //se puede tener un seeder de solicitudes
    @PutMapping
    public SolicitudOutputDTO crear(@RequestBody SolicitudInputDTO solicitudInputDTO) {
        return solicitudDeEliminacionService.crear(solicitudInputDTO);
    }

    @PutMapping("/{id}")
    public void evaluar(@PathVariable Long id, @RequestBody boolean evaluacion,@RequestBody String nombreEvaluador) {
        solicitudDeEliminacionService.evaluar(id, evaluacion,nombreEvaluador);
    }

    @GetMapping("/{id}")
    public SolicitudOutputDTO findById(@PathVariable Long id) {
        return solicitudDeEliminacionService.findById(id);
    }
}