package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Data;

@Data
public class HechoInputDTOExternal {
        private String titulo;
        private String descripcion;
        private String categoria;
        private Double latitud;
        private Double longitud;
        private String fecha;
        private Long id;
        private String tipoContenidoMultimedia;
        private String path;
        private char origen;
        private String fechaUltimoIngresoDeDatos;
}
