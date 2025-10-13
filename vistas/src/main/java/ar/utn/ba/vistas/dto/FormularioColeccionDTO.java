package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormularioColeccionDTO {
    private String idDeColeccion;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private LocalDate fechaAcontecimientoMinima;
    private LocalDate fechaAcontecimientoMaxima;
    private LocalDate fechaCargaMinima;
    private LocalDate fechaCargaMaxima;
    private String tipoDeOrigen;
    private List<Long> fuentes = new ArrayList<>();
    private List<String> consensos = new ArrayList<>();
}