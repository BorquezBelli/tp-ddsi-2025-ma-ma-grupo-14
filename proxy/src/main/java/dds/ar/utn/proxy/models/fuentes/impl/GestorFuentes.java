package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;
import dds.ar.utn.proxy.models.fuentes.IFuenteCompleta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GestorFuentes implements IFuenteCompleta {
    private final List<IFuenteBase> fuentesBasicas;
    private final List<IFuenteAvanzada> fuentesAvanzadas;

    public GestorFuentes(
            List<IFuenteBase> fuentesBasicas,
            List<IFuenteAvanzada> fuentesAvanzadas) {

        this.fuentesBasicas = fuentesBasicas;
        this.fuentesAvanzadas = fuentesAvanzadas;
    }


    @Override
    public List<Coleccion> buscarTodasLasColecciones(Long ID_Metamapa) {
        return List.of();
    }

    @Override
    public List<Hecho> buscarHechosDeColeccion(Long ID_Metamapa, String identificador) {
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
    public List<Hecho> buscarTodosLosHechos() {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechos().stream())
                .toList();
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDe(String tipoDeFuente) {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosDe(tipoDeFuente).stream())
                .toList();
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, Long idFuente) {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente).stream())
                .toList();
    }
}
