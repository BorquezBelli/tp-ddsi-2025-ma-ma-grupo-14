package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;

import java.io.IOException;

public interface ISeederService {
    public void inicializar() throws IOException;
}
