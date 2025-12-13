package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import jakarta.persistence.*;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("categoria")
public class CriterioCategoria  extends Criterio {

    @ManyToOne
    @JoinColumn(name = "categoria_id", referencedColumnName = "clave" )
    private Categoria categoria;

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        if(unHecho.getCategoria() != null ){
            return unHecho.getCategoria().equals(this.categoria);
        }
        return false;

    }

    @Override
    public String getQueryParamValue() {
        return categoria.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "categoria";
    }
}
