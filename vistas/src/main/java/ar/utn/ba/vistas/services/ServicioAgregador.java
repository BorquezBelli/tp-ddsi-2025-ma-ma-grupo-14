package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.ColeccionListadaDTO;
import ar.utn.ba.vistas.dto.HechoListadoDTO;
import ar.utn.ba.vistas.dto.ListadoDeHechosYFiltrosDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ServicioAgregador {

    private final WebClient agregador;

    public ServicioAgregador( @Value("${agregador_port}") String url_agregador) {
        this.agregador = WebClient.create(url_agregador);
    }

    public ListadoDeHechosYFiltrosDTO pedirHechosYFiltros(){
        return null;
    }

    public PaginaColeccionesDTO mostrarColeccionesPaginadas(int pagina){return null;}

    public List<ColeccionListadaDTO> listarColecciones() {
        return null;
    }

    public SolicitudDTO buscarSolicitud(Long idSolicitud){return null;}
}
