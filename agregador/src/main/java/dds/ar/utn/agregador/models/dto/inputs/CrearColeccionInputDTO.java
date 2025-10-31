package dds.ar.utn.agregador.models.dto.inputs;

import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearColeccionInputDTO {

    private String idDeColeccion;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String localidad;
    private String fechaAcontecimientoMinima;
    private String fechaAcontecimientoMaxima;
    private String fechaCargaMinima;
    private String fechaCargaMaxima;
    private String tipoDeOrigen;
    private List<Long> fuentes;
    private List<String> consensos;
}
