package dds.ar.utn.estatica.models.entities.fuente;

import dds.ar.utn.estatica.models.entities.Hecho;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public class Fuente {
    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private MultipartFile archivo;
    private EstrategiaDeLectura estrategia;

    public List<Hecho> leerArchivo(){
        return this.estrategia.leer(this.archivo);
    }

    public void cambiarEstrategia(EstrategiaDeLectura estrategiaNueva){
        this.estrategia = estrategiaNueva;
    }
}