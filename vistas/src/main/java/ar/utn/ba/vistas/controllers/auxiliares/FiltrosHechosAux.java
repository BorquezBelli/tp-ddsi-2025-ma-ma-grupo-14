package ar.utn.ba.vistas.controllers.auxiliares;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FiltrosHechosAux {

    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaMinima;
    private String fechaMaxima;
    private String fechaCargaMinima;
    private String fechaCargaMaxima;
    private String origen;
    private int page;

}
