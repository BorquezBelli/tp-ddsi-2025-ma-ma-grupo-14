package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Getter;

@Getter
public class SolicitudDeteccionDeSpam {
    private final String texto;

    public SolicitudDeteccionDeSpam(String texto){
        this.texto = texto;
    }
}
