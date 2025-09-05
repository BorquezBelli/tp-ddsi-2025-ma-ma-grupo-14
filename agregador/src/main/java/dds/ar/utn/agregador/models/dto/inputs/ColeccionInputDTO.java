package dds.ar.utn.agregador.models.dto.inputs;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Data
public class ColeccionInputDTO {

    private String titulo;
    private String descripcion;

}
