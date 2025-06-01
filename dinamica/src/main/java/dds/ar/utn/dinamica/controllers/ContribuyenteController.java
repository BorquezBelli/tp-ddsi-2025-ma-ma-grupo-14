package dds.ar.utn.dinamica.controllers;

import dds.ar.utn.dinamica.models.dtos.output.ContribuyenteOutputDTO;
import dds.ar.utn.dinamica.models.entities.Contribuyente;
import dds.ar.utn.dinamica.services.IContribuyenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Para esta entrega me alcanza con el ID del contribuyente
@RestController
@RequestMapping("/api/contribuyentes")
public class ContribuyenteController {
    @Autowired
    private IContribuyenteService contribuyenteService;

    public List<ContribuyenteOutputDTO> findAll() {
       return contribuyenteService.findAll();
    }
}
