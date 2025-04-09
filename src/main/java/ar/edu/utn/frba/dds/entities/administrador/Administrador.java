package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;
import ar.edu.utn.frba.dds.entities.Hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;

public class Administrador {
    @Getter private String nombre;
    public Coleccion crearColeccion(Coleccion coleccionCreada);
    public List<Hecho> importarHechos(Fuente fuenteImportadora);
    public Boolean solicitudDeEliminacionAceptada(SolicitudDeEliminacion solicitudAevaluar);
}
