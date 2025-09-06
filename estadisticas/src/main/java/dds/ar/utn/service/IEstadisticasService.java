package dds.ar.utn.service;

import org.springframework.stereotype.Service;

@Service
public interface IEstadisticasService {

    String buscarProvinciaConMasHechosDeColeccion(String id);
    String buscarCategoriaConMasHechos();
    String buscarProvinciaConMasHechosDeCategoria(String categoria);
    String buscarHoraConMasHechosDeCategoria(String categoria);
    String buscarCantidadDeSolicitudesDeEliminacionSpam();
    String generarArchivoCSV();
}
