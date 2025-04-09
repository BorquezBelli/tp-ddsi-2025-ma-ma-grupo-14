package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.Hecho.Categoria;
import ar.edu.utn.frba.dds.entities.Hecho.Hecho;
import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CaracteristicaCategoria implements ICaracteristica {
    Categoria categoria;
}
