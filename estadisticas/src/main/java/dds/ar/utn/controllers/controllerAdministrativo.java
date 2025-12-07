package dds.ar.utn.controllers;

import dds.ar.utn.service.IRepositorioService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estadisticas/administrativo")
public class controllerAdministrativo {
    private final IRepositorioService repositorioService;

    public controllerAdministrativo(IRepositorioService repositorioService){
        this.repositorioService = repositorioService;
    }

    @DeleteMapping("/hechos/{id}")
    public ResponseEntity.BodyBuilder eliminarHecho(@PathVariable String idHecho){
        repositorioService.eliminarHecho(idHecho);
        return ResponseEntity.ok();
    }

    @DeleteMapping("colecciones/{id}")
    public ResponseEntity.BodyBuilder eliminarColeccion(@PathVariable String idColeccion){
        repositorioService.eliminarColeccion(idColeccion);
        return ResponseEntity.ok();
    }
}
