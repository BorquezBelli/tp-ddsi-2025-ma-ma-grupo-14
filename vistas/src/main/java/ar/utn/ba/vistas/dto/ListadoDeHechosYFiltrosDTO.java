package ar.utn.ba.vistas.dto;

import lombok.Data;

import java.util.List;

@Data
public class ListadoDeHechosYFiltrosDTO {
    private List<HechoListadoDTO> hechos;
    private List<String> categorias;
    private List<String> origenes;
    private List<String> provincias;
    private List<String> municipios;
    private List<String> ciudades;
    private List<String> modosDeNavegacion;
}
