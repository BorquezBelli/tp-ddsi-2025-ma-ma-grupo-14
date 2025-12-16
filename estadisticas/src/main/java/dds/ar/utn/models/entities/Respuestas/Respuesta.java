package dds.ar.utn.models.entities.Respuestas;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "Respuestas")
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "Pregunta")
    private TipoPregunta tipoPregunta;

    @Column(name = "Respuesta")
    private String respuestaPregunta;

    @Column(name = "ColeccionId")
    private String coleccionId;

    @Column(name = "CategoriaId")
    private String categoriaId;

    public static Respuesta of(TipoPregunta tipoPregunta, String respuestaPregunta, String coleccionId, String categoriaId) {
        return Respuesta.builder()
                .tipoPregunta(tipoPregunta)
                .respuestaPregunta(respuestaPregunta)
                .coleccionId(coleccionId)
                .categoriaId(categoriaId)
                .build();
    }
}
