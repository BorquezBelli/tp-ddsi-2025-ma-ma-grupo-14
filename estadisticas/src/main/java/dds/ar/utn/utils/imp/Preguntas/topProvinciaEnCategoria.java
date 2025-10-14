package dds.ar.utn.utils.imp.Preguntas;



import dds.ar.utn.models.entities.Categoria;
import dds.ar.utn.models.repositories.ICategoriaRepository;
import dds.ar.utn.models.repositories.IHechoRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class topProvinciaEnCategoria implements IPregunta{

    private final IHechoRepository hechoRepository;
    private final ICategoriaRepository categoriaRepository;

    public topProvinciaEnCategoria(IHechoRepository hechoRepository, ICategoriaRepository categoriaRepository) {
        this.hechoRepository = hechoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Respuesta> realizarPregunta() {
        List<Respuesta> respuestas = new ArrayList<>();

        for (Categoria categoria : categoriaRepository.findAll()) {
            List<Object[]> resultado = hechoRepository
                    .obtenerProvinciaConMasHechosDeCategoria(categoria.getClave());

            if (!resultado.isEmpty()) {
                Object[] fila = resultado.get(0);
                String provincia = (String) fila[0];
                Number cantidad = (Number) fila[1];

                String contenido = "Categoría: " + categoria.getNombre() + " - Provincia: " + provincia + " (" + cantidad.longValue() + " hechos)";

                respuestas.add(Respuesta.of(TipoPregunta.TOP_PROVINCIA_DE_CATEGORIA, contenido,categoria.getClave(),null));
            }
        }

        return respuestas;
    }
}
