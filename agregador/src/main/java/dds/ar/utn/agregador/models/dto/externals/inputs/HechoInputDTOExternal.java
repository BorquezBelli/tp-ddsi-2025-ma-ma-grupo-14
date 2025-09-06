package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Data;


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
        private String tipoContenidoMultimedia;
        private String path;
        private String tipoDeOrigen;
        private String contribuyente;
        private String provincia;
        private String municipio;
        private String ciudad;
}
