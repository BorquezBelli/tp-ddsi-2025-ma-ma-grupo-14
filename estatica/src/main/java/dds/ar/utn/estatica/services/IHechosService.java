package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IHechosService {
    public List<HechoOutputDTO> buscarTodos();
}
