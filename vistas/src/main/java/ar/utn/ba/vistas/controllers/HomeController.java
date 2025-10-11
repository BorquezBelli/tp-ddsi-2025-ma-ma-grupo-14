package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.ColeccionListadaDTO;
import ar.utn.ba.vistas.dto.HechoListadoDTO;
import ar.utn.ba.vistas.dto.PaginaDeColeccionesDTO;
import ar.utn.ba.vistas.dto.PaginaDeHechos;
import ar.utn.ba.vistas.services.ServicioAgregador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ServicioAgregador servicioAgregador;

    @GetMapping("/home")
    public String home(Model model) {
        FiltrosHechosAux filtros = new FiltrosHechosAux();
        filtros.setPage(0);
        PaginaDeHechos paginaHechos = servicioAgregador.pedirHechos(filtros);
        PaginaDeColeccionesDTO paginaColecciones = servicioAgregador.mostrarColeccionesPaginadas(0);
        //primera pagina en ambos era 0... no?

        List<HechoListadoDTO> hechosDestacados = paginaHechos.getHechos();
        List<ColeccionListadaDTO> coleccionesDestacadas = paginaColecciones.getColecciones();

        model.addAttribute("hechosDestacados", hechosDestacados);
        model.addAttribute("coleccionesDestacadas", coleccionesDestacadas);

        return "landing";
    }

    @GetMapping("/")
    public String landing() {
        return "redirect:/home";
    }

    @GetMapping("/informacion-legal")
    public String informacionLegal() {
        return "informacion_legal_privacidad";
    }

    @GetMapping("/crear-cuenta")
    public String crearCuenta() {
        return "crear_cuenta";
    }

    @GetMapping("/iniciar-sesion")
    public String login() {
        return "login";
    }

    @GetMapping("/404")
    public String notFound(Model model) {
        model.addAttribute("titulo", "No encontrado");
        return "404";
    }

    @GetMapping("/403")
    public String accessDenied(Model model) {
        model.addAttribute("titulo", "Acceso denegado");
        model.addAttribute("mensaje", "No tiene permiso para acceder a este recurso.");
        return "403";
    }


}
