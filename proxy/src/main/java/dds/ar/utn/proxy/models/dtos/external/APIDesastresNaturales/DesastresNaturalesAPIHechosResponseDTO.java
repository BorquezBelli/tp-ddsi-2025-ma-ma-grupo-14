package dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales;


import lombok.Data;

import java.util.List;

@Data
public class DesastresNaturalesAPIHechosResponseDTO {
    private List<DesastresNaturalesAPIHechoDTO> hechosDTOS;
}

// Esto es lo que responde la API