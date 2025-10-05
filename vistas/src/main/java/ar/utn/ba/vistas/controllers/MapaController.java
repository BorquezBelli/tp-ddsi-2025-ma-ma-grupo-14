package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.models.HechoReducidoMapaDTO;
import ar.utn.ba.vistas.services.ServicioAgregador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/mapa")
public class MapaController {
    private final ServicioAgregador servicioAgregador;


    public MapaController(ServicioAgregador servicioAgregador) {
        this.servicioAgregador = servicioAgregador;
    }

    @GetMapping
    public String mostrarMapa(Model model){
        List<HechoReducidoMapaDTO> hechos = servicioAgregador.obtenerHechosReducidos();
        model.addAttribute("titulo","Mapa de Hechos");
        model.addAttribute("hechos", hechos);
        return "mapa";
    }
}
