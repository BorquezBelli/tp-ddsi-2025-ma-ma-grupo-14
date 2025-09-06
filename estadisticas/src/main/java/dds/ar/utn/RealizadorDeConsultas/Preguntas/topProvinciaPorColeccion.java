package dds.ar.utn.RealizadorDeConsultas.Preguntas;


import dds.ar.utn.models.entities.Coleccion;
import dds.ar.utn.models.entities.Repositories.IColeccionRepository;
import dds.ar.utn.models.entities.Repositories.IHechoRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class topProvinciaPorColeccion implements IPregunta {

    private final IColeccionRepository coleccionRepository;
    private final IHechoRepository hechoRepository;

    public topProvinciaPorColeccion(
            IColeccionRepository coleccionRepository,
            IHechoRepository hechoRepository
    ){
        this.coleccionRepository = coleccionRepository;
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<Respuesta> realizarPregunta() {
        List<Respuesta> respuestas = new ArrayList<>();

        for (Coleccion coleccion : coleccionRepository.findAll()) {
            List<Object[]> resultado = hechoRepository.obtenerProvinciaConMasHechos(coleccion.getId());

            if(!resultado.isEmpty()){
                Object[] fila = resultado.get(0);
                String provincia = (String) fila[0];
                Long cantidad = (Long) fila[1];

                String contenido = "Coleccion: " + coleccion.getTitulo() + "- Provincia: " + provincia + "(" + cantidad + "hechos)";

                respuestas.add(Respuesta.of(TipoPregunta.TOP_PROVINCIA_COLECCION, contenido));
            }
        }
        return respuestas;
    }
}
