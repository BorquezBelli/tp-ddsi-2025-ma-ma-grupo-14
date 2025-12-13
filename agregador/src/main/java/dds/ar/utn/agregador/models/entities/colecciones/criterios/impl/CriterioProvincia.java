package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Provincia;
import jakarta.persistence.*;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("provincia")
public class CriterioProvincia extends Criterio {

    @ManyToOne
    @JoinColumn(name = "provincia_id",referencedColumnName = "clave")
    private Provincia provincia;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        if (unHecho.getProvincia() != null){
            return unHecho.getProvincia().equals(provincia);
        }
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return provincia.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "provincia";
    }
}
