package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListadoDeHechosYFiltrosDTO {
    private List<HechoListadoDTO> hechos = new ArrayList<>();
    private List<String> categorias= new ArrayList<>();
    private List<String> origenes= new ArrayList<>();
    private List<String> provincias= new ArrayList<>();
    private List<String> municipios= new ArrayList<>();
    private List<String> ciudades= new ArrayList<>();
    private List<String> modosDeNavegacion= new ArrayList<>();
}
