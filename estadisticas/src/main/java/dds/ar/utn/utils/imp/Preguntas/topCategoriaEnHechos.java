package dds.ar.utn.utils.imp.Preguntas;


import dds.ar.utn.models.repositories.IHechoRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class topCategoriaEnHechos implements IPregunta {
    private final IHechoRepository hechoRepository;

    public topCategoriaEnHechos(IHechoRepository hechoRepository) {
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<Respuesta> realizarPregunta() {
        List<Respuesta> respuestas = new ArrayList<>();

        List<Object[]> resultado = hechoRepository.obtenerCategoriaConMasHechos();

        if (!resultado.isEmpty()) {
            Object[] fila = resultado.get(0);
            String categoria = (String) fila[0];
            Number cantidad = (Long) fila[1];

            String contenido = "Categoría con más hechos: "
                    + categoria + " (" + cantidad.longValue() + " hechos)";

            respuestas.add(Respuesta.of(TipoPregunta.CATEGORIA_MAS_HECHOS, contenido,null,categoria));
        }

        return respuestas;
    }
}
