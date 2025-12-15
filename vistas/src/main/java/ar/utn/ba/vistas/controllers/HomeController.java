package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.*;
import ar.utn.ba.vistas.dto.auth.SignUpForm;
import ar.utn.ba.vistas.dto.auth.SignUpResponse;
import ar.utn.ba.vistas.exceptions.DuplicateUsernameException;
import ar.utn.ba.vistas.exceptions.ValidationException;
import ar.utn.ba.vistas.services.AuthenticationService;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.utils.INormalizador;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Controller
public class HomeController {

    private static final Logger log = LoggerFactory.getLogger(HomeController.class);

    @Autowired
    private ServicioAgregador servicioAgregador;

    @Autowired
    private INormalizador normalizador;

    @Autowired
    private AuthenticationService externalAuthService;



    @GetMapping("/debug-auth")
    @ResponseBody
    public Object debugAuth() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    @GetMapping("/home")
    public String home(Model model, Authentication authentication) {

        List<HechoListadoDTO> hechosDestacados = servicioAgregador.obtenerHechosDestacados();
        for(HechoListadoDTO hecho : hechosDestacados){
            if(hecho.getFechaCarga() != null){
                LocalDateTime fechaCarga = normalizador.normalizarFecha(hecho.getFechaCarga());
                hecho.setFechaCarga(normalizador.enriquecerFecha(fechaCarga));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }
        }
        List<ColeccionListadaDTO> coleccionesDestacadas = servicioAgregador.obtenerColeccionesDestacadas();

        model.addAttribute("hechosDestacados", hechosDestacados != null ? hechosDestacados : Collections.emptyList());
        model.addAttribute("coleccionesDestacadas", coleccionesDestacadas != null ? coleccionesDestacadas : Collections.emptyList());

        return "landing";
    }

    @GetMapping("/")
    public String landing() {
        return "redirect:/home";
    }

    @GetMapping("/informacion-legal")
    public String informacionLegal(Model model) {
        model.addAttribute("titulo", "Información legal y privacidad");
        return "informacion_legal_privacidad";
    }

    @GetMapping("/crear-cuenta")
    public String mostrarFormularioCuenta(Model model) {
        model.addAttribute("signUpForm", new SignUpForm());
        model.addAttribute("titulo", "Crear cuenta");
        return "crear_cuenta";
    }

    @GetMapping("/iniciar-sesion")
    public String mostrarFormularioLogIn(RedirectAttributes redirectAttributes) {
        return "login";
    }

    // NO hace falta un metodo EXPLICITO PARA AGARRAR EL FORMULARIO DE LOG IN, SPRING SECURITY RECUPERA ESOS DATOS EN EL

    @PostMapping("/sign-up")
    public String signUp(@ModelAttribute("signUpForm") SignUpForm signUpForm,BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) { //esta si es necesaria
        try {
            SignUpResponse signUpResponse= externalAuthService.signUp(signUpForm);
            redirectAttributes.addFlashAttribute("mensaje", "Cuenta creada con éxito");//todo agregar alguna pantallita o algo en login para cuando sea despues de haber creado cuenta
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");//todo agregar alguna pantallita o algo en login para cuando sea despues de haber creado cuenta
            return "redirect:/iniciar-sesion";
        }
        catch (ValidationException e) {
            convertirValidationExceptionABindingResult(e, bindingResult);
            model.addAttribute("titulo", "Crear cuenta");
            return "crear_cuenta";
        }
        catch (DuplicateUsernameException e) {
            bindingResult.rejectValue("username", "error.username", e.getMessage());
            model.addAttribute("titulo", "Crear cuenta");
            return "crear_cuenta";
        }
        catch (Exception e) {
            log.error("Error al crear cuenta", e);
            model.addAttribute("error", "Error al crear cuenta: " + e.getMessage());
            model.addAttribute("titulo", "Crear cuenta");
            return "crear_cuenta";
        }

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

    private void convertirValidationExceptionABindingResult(ValidationException e, BindingResult bindingResult) {
        if(e.hasFieldErrors()) {
            e.getFieldErrors().forEach((field, error) -> bindingResult.rejectValue(field, "error." + field, error));
        }
    }

}
