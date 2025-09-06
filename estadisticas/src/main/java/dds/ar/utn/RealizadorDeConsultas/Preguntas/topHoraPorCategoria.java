package dds.ar.utn.RealizadorDeConsultas.Preguntas;


import dds.ar.utn.models.entities.Categoria;
import dds.ar.utn.models.entities.Repositories.ICategoriaRepository;
import dds.ar.utn.models.entities.Repositories.IHechoRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;

import java.util.ArrayList;
import java.util.List;

public class topHoraPorCategoria implements IPregunta{
    private final ICategoriaRepository categoriaRepository;
    private final IHechoRepository hechoRepository;

    public topHoraPorCategoria(ICategoriaRepository categoriaRepository,
                               IHechoRepository hechoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<Respuesta> realizarPregunta() {
        List<Respuesta> respuestas = new ArrayList<>();

        for (Categoria categoria : categoriaRepository.findAll()) {
            List<Object[]> resultado =
                    hechoRepository.obtenerHoraConMasHechosDeCategoria(categoria.getClave());

            if (!resultado.isEmpty()) {
                Object[] fila = resultado.get(0);
                Integer hora = (Integer) fila[0];
                Number cantidad = (Number) fila[1];

                String contenido = "Categoría: " + categoria.getNombre() +
                        " - Hora del día: " + hora + ":00" +
                        " (" + cantidad.longValue() + " hechos)";

                respuestas.add(Respuesta.of(TipoPregunta.TOP_HORA_DE_CATEGORIA, contenido));
            }
        }

        return respuestas;
    }
}
