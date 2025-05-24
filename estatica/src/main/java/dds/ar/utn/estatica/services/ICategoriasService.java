package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.output.CategoriaOutputDTO;

import java.util.List;

public interface ICategoriasService {
    List<CategoriaOutputDTO> buscarTodas();
}
