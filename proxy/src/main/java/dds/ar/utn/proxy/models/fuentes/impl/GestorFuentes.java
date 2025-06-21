package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;
import dds.ar.utn.proxy.models.fuentes.IFuenteCompleta;
import dds.ar.utn.proxy.models.fuentes.IFuenteConBusquedaPorID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GestorFuentes implements IFuenteCompleta {
    private final List<IFuenteBase> fuentesBasicas;
    private final List<IFuenteConBusquedaPorID> fuentesConId;
    private final List<IFuenteAvanzada> fuentesAvanzadas;

    public GestorFuentes(
            List<IFuenteBase> fuentesBasicas,
            List<IFuenteConBusquedaPorID> fuentesConId,
            List<IFuenteAvanzada> fuentesAvanzadas) {

        this.fuentesBasicas = fuentesBasicas;
        this.fuentesConId = fuentesConId;
        this.fuentesAvanzadas = fuentesAvanzadas;
    }


    @Override
    public List<Coleccion> buscarTodasLasColecciones(String nombreMetamapa) {
        return List.of();
    }

    @Override
    public List<Hecho> buscarHechosDeColeccion(String nombreMetamapa, String identificador) {
        return List.of();
    }

    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacionInputDTO) {
        return null;
    }

    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(Filtro filtro) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosFiltrando(filtro).stream())
                .toList();
    }


    @Override
    public Hecho buscarHechoPorID(long id) {
        return fuentesConId.stream()
                .map(f -> f.buscarHechoPorID(id))
                .findFirst()
                .orElse(null); //Ver como manejar si llega a ser NULL con los de agregador
    }

    @Override
    public List<Hecho> buscarTodosLosHechos() {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechos().stream())
                .toList();
    }
}
