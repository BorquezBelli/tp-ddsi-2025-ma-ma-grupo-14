package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("proxy/hechos")
public class HechoController {

    private final IHechoService hechoService;

    public HechoController(IHechoService hechoService){
        this.hechoService = hechoService;
    }

    @GetMapping
    public List<HechoOutputDTO> buscarTodos(){return this.hechoService.buscarTodos();}



}
