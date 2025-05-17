package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Setter;

@Setter
public class RespuestaDeteccionDeSpam {
    private boolean esSpam;
    public boolean esSpam() {
        return esSpam;
    }
}
