package dds.ar.utn.agregador.models.dto.externals.inputs;

import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import lombok.Data;

import java.util.List;


@Data
public class HechoInputDTOExternal {
        private String id;
        private String titulo;
        private String descripcion;
        private String categoria;
        private Double latitud;
        private Double longitud;
        private String fechaAcontecimiento;
        private String fechaReporte;
        private List<ContenidoMultimediaInputDTOExternal> contenidoMultimediaDTOExternalList;
        private String tipoDeOrigen;
        private String contribuyente;
        private String provincia;
        private String municipio;
        private String ciudad;
}
