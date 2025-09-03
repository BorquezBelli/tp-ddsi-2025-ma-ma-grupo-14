package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IConversorDTOAHecho {
    Hecho convertirDTOAHecho(HechoServiciosExternosDTO dto, Categoria categoria);
}
