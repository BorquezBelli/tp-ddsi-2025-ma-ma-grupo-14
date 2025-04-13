package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import lombok.Getter;

@Getter
public class CaracteristicaFecha  implements ICaracteristica {
    LocalDate fecha;

    public CaracteristicaFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.ocurrioElDia(fecha);
    }

}
