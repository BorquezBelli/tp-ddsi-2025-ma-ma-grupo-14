package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;

import jakarta.persistence.*;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("ciudad")
public class CriterioCiudad extends Criterio {

    @ManyToOne
    @JoinColumn(name = "ciudad_id", referencedColumnName = "clave")
    private Ciudad ciudad;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        if (unHecho.getCiudad() != null){
            return unHecho.getCiudad().equals(ciudad);
        }
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return ciudad.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "ciudad";
    }
}
