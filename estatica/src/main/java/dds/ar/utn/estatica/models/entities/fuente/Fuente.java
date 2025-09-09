package dds.ar.utn.estatica.models.entities.fuente;

import dds.ar.utn.estatica.models.entities.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


public class Fuente {
    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String archivo;
    private EstrategiaDeLectura estrategia;

    public List<Hecho> leerArchivo(){
        return this.estrategia.leer(this.archivo);
    }

    public void cambiarEstrategia(EstrategiaDeLectura estrategiaNueva){
        this.estrategia = estrategiaNueva;
    }
}