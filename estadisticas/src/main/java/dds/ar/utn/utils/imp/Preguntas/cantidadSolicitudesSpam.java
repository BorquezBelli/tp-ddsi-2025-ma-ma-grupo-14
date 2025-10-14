package dds.ar.utn.utils.imp.Preguntas;



import dds.ar.utn.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class cantidadSolicitudesSpam implements IPregunta{
    private final ISolicitudDeEliminacionRepository solicitudRepo;

    public cantidadSolicitudesSpam(ISolicitudDeEliminacionRepository solicitudRepo) {
        this.solicitudRepo = solicitudRepo;
    }

    @Override
    public List<Respuesta> realizarPregunta() {
        List<Respuesta> respuestas = new ArrayList<>();

        long cantidad = solicitudRepo.contarSpam();

        String contenido = "Solicitudes marcadas como spam: " + cantidad;
        respuestas.add(Respuesta.of(TipoPregunta.CANTIDAD_SOLICITUDES_SPAM, contenido,null,null));

        return respuestas;
    }
}
