package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

import java.util.List;

public class Fuente {
    @Getter
    private String ubicacionArchivo=null; //puede ser una direccion en el sistema o un url, distinguibles por http
    public List<Hecho> getHechos() {
        return null;
    }
    Fuente(String ubicacionArchivo) {
        this.ubicacionArchivo = ubicacionArchivo;
    }
}
