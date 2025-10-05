package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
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
    public List<ColeccionMetamapaDTO> buscarColeccionesActualizadasEn(String fechaActualizacion) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarColeccionesActualizadasEn(fechaActualizacion).stream())
                .toList();
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String idMetamapa, String modoDeNavegacion, Filtro filtro) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.navegarColeccion(idMetamapa,modoDeNavegacion, filtro).stream())
                .toList();
    }

    @Override
    public SolicitudDeEliminacion enviarSolicitud(SolicitudDeEliminacion solicitudEliminacionInputDTO) {
        return null;
    } //TODO

    @Override
    public List<HechoServiciosExternosDTO> buscarTodosLosHechosActualizadosEn(String fechaActualizacion) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosActualizadosEn(fechaActualizacion).stream())
                .toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(Filtro filtro) {
        return fuentesAvanzadas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechosFiltrando(filtro).stream())
                .toList();
    }


    @Override
    public List<HechoServiciosExternosDTO>  buscarTodosLosHechos() {
        return fuentesBasicas.stream()
                .flatMap(fuente -> fuente.buscarTodosLosHechos().stream())
                .toList();
    }

}
