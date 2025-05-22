package dds.ar.utn.agregador.models.entities.hechos.datos;

import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.ContenidoMultimedia;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor//todos los hechos siempre tienen estos datos
@Builder
public class HechoData {

    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;
    private ContenidoMultimedia contenidoMultimedia; //los estaticos no tendran

    // aca pense en separa los HechosData en 2
    // HechoDataE y HechoDataD y que cumplan la misma interfaz, nada mas para que los D tienen posible contenido multimedia
    //pero al interactuar siempre con la interfaz, igualmente teniamos que consultar el origen antes
    //entonces es al pedo separar en clases porque una tiene atributos que otra no tiene solo por el origen, asi que,
    //lo unico que separamos es en metadatos y datos, nada mas
    // con los metadatos tambien los iba a separar en clases segun origen, lo que era al pedo porque igual iba a tener que chequear origen para saber si me iba a dar null luego

    public static HechoData of(String titulo,String descripcion,Categoria categoria,Ubicacion ubicacion, LocalDate fecha, ContenidoMultimedia contenidoMultimedia) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .ubicacion(ubicacion)
                .fecha(fecha)
                .contenidoMultimedia(contenidoMultimedia)
                .build();
    }
}
