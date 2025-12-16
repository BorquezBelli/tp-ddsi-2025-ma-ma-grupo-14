package dds.ar.utn.proxy.models.dtos.external.servicioExternos;


import lombok.Data;

import java.util.List;

@Data
public class HechosResponseServiciosExternosDTO {
    private List<HechoAPIDesastresInputDTO> hechosDTOS;
}

// Esto es lo que responde la API