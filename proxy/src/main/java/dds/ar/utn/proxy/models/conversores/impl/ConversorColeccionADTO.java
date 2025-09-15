package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorColeccionADTO;
import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class ConversorColeccionADTO implements IConversorColeccionADTO {

    @Override
    public ColeccionOutputDTO convertirColeccionADTO(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
        coleccionOutputDTO.setHandle(coleccion.getId());
        coleccionOutputDTO.setHechos(new ArrayList<>());
        return coleccionOutputDTO;

    }
}
