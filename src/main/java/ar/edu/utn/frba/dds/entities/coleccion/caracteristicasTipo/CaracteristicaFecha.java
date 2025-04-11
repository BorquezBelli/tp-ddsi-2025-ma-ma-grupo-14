package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import java.util.Calendar;
import java.util.Date;
import lombok.Getter;

@Getter
public class CaracteristicaFecha  implements ICaracteristica {
    Date fecha;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        //una cosa, date funciona con año, mes, dia, hora, minuto, segundo y milisegundo
        //Interpreto yo que a mi solo me interesa el dia, mes y año
        //Entonces, voy a hacer una cosa

        Calendar fechaCaracteristica = Calendar.getInstance();//#tipasoGrok
        Calendar fechaHecho = Calendar.getInstance();
        fechaCaracteristica.setTime(this.fecha);
        fechaHecho.setTime(unHecho.getFechaAcontecimiento());

        return fechaCaracteristica.get(Calendar.YEAR) == fechaHecho.get(Calendar.YEAR) &&
               fechaCaracteristica.get(Calendar.MONTH) == fechaHecho.get(Calendar.MONTH) &&
               fechaCaracteristica.get(Calendar.DAY_OF_MONTH) == fechaHecho.get(Calendar.DAY_OF_MONTH);
    }

}
