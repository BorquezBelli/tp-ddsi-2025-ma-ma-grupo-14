package dds.ar.utn.proxy.services;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IDesastresNaturalesAPIService {
    public List<HechoOutputDTO> obtenerTodos();
}

//SEGURAMENTE ESTA INTERFAZ VUELE
