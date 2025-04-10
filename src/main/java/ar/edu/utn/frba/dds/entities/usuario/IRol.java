package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public interface IRol {
    void subirHecho(Hecho hecho); // Method común a ambos roles
    void solicitarEliminacion(Hecho hecho); // Method exclusivo de contribuyentes
}
