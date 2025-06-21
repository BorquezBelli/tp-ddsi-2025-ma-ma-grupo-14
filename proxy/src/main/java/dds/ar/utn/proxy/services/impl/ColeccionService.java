package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorColeccionADTO;
import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteCompleta;
import dds.ar.utn.proxy.services.IColeccionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColeccionService implements IColeccionService {
    private final IFuenteCompleta gestorFuentes;
    private final IConversorHechoADTO conversorHechoADTO;
    private final IConversorColeccionADTO conversorColeccionADTO;

    public ColeccionService(IFuenteCompleta gestorFuentes, IConversorHechoADTO conversorHechoADTO, IConversorColeccionADTO conversorColeccionADTO) {
        this.gestorFuentes = gestorFuentes;
        this.conversorHechoADTO = conversorHechoADTO;
        this.conversorColeccionADTO = conversorColeccionADTO;
    }

    @Override
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(String nombreMetamapa) {
        return gestorFuentes.buscarTodasLasColecciones(nombreMetamapa).stream().map(conversorColeccionADTO::convertirColeccionADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaColeccionDe(String nombreMetamapa, String handle) {
        return gestorFuentes.buscarHechosDeColeccion(nombreMetamapa , handle).stream().map(conversorHechoADTO::convertirHechoADTO).toList();
    }

}
