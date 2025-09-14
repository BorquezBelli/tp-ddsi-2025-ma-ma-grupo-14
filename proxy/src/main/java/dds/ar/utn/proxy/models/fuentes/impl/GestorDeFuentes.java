package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GestorDeFuentes implements IGestorDeFuentes {
    private final List<IFuenteBase> fuentesBasicas;
    private final List<IFuenteAvanzada> fuentesAvanzadas;

    public GestorDeFuentes(
            List<IFuenteBase> fuentesBasicas,
            List<IFuenteAvanzada> fuentesAvanzadas) {

        this.fuentesBasicas = fuentesBasicas;
        this.fuentesAvanzadas = fuentesAvanzadas;
    }


    @Override
    public List<ColeccionMetamapaDTO> buscarTodasLasColecciones() {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarTodasLasColecciones().stream())
                .toList();
    }

    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacionInputDTO) {
        return null;
    } //TODO

    @Override
    public List<Hecho> buscarTodosLosHechosFiltrando(String nombreFuente, Filtro filtro) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosFiltrando(nombreFuente, filtro).stream())
                .toList();
    }


    @Override
    public List<HechoServiciosExternosDTO>  buscarTodosLosHechos() {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechos().stream())
                .toList();
    }

    @Override
    public List<HechoServiciosExternosDTO>  buscarTodosLosHechosDe(String tipoDeFuente) {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosDe(tipoDeFuente).stream())
                .toList();
    }

    @Override
    public List<HechoServiciosExternosDTO>  buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente).stream())
                .toList();
    }
}
