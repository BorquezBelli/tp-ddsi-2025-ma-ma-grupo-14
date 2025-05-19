package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IHechoRepository {
    boolean existsByIdOriginalAndFuente(String idFuente);
    void save(Hecho hecho);
    public List<Hecho> findAll();
    public Hecho buscarPorId(Long id);
    Hecho persistirSiNoExiste(Hecho hecho);
    boolean delete(Long id);
}
