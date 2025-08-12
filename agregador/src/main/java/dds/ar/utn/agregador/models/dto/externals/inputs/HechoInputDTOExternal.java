package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Data;

import java.util.List;

@Data
public class HechoInputDTOExternal {
        private String titulo;
        private String descripcion;
        private String categoria;
        private Double latitud;
        private Double longitud;
        private String fechaAcontecimiento;
        private String fechaReporte;
        private Long idDeHechoEnFuente;
        private String tipoContenidoMultimedia;
        private String path;
        private String nombreDeOrigen;
        private List<String> consensos;
        private String tipoDeOrigen;
        private String contribuyente;
}
