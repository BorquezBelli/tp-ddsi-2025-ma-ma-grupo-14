package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;

public interface IConversorDTOAColeccion {
    Coleccion convertirDTOAColeccion(ColeccionMetamapaDTO dto);
}
