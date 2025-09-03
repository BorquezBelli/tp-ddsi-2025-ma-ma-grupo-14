package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.entities.Categoria;

public interface ICategoriaService {
    Categoria normalizarCategoria(String categoria);
}
