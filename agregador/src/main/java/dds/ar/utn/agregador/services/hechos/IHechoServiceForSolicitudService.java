package dds.ar.utn.agregador.services.hechos;

public interface IHechoServiceForSolicitudService {
    void marcarEliminadoPorId(String id);
    boolean existeHecho(String id);
}

