package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IHechoRepository {
    Hecho findByIDFuente(String idFuente);
    Hecho save(Hecho hecho);
    public List<Hecho> findAll();
    public Hecho buscarPorId(Long id);
    Hecho persistirHecho(Hecho hecho);
    Hecho delete(Long id);
    List<Hecho> hechosIguales(Hecho hechoAChequearConsenso);
    List<Hecho> buscarPorTitulo(String titulo);
}
