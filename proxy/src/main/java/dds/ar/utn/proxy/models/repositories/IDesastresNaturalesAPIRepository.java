package dds.ar.utn.proxy.models.repositories;

import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IDesastresNaturalesAPIRepository {
    public void guardarHechos(List<Hecho> listaHechos);
    public List<Hecho> devolverTodos();
    public Hecho buscarPorId(Long id);
}
