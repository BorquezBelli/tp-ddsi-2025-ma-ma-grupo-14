package ar.edu.utn.frba.dds.entities.fuente;

import lombok.Getter;

@Getter
public class FuenteEstatica extends Fuente {

    private String ubicacionArchivo=null; //puede ser una direccion en el sistema o un url, distinguibles por http

    public FuenteEstatica(String ubicacionArchivo) {
        this.ubicacionArchivo = ubicacionArchivo;
        hechos=SistemaDeArchivos.leerArchivo(ubicacionArchivo);
    }

}