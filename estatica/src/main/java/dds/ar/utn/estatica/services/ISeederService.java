package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;

public interface ISeederService {
    public void inicializar();
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
}
