package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ContenidoMultimedia {
    private tipoContenidoMultimedia tipo;
    private String path;

    public ContenidoMultimedia(tipoContenidoMultimedia tipo, String path) {
        this.tipo = tipo;
        this.path = path;
    }

}
