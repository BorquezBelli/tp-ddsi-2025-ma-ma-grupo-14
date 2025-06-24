package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.input.Consenso;
import dds.ar.utn.proxy.models.dtos.input.HechoConsensuadoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;
import dds.ar.utn.proxy.models.fuentes.IFuenteAvanzada;
import dds.ar.utn.proxy.models.fuentes.IFuenteCompleta;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IFuenteCompleta gestorFuentes;
    private final IConversorHechoADTO conversorHechoADTO;

    public HechoService(IHechoRepository hechoRepository,
                        IFuenteCompleta gestorFuentes,
                        IConversorHechoADTO conversorHechoADTO) {

        this.hechoRepository = hechoRepository;
        this.gestorFuentes = gestorFuentes;
        this.conversorHechoADTO = conversorHechoADTO;
    }


    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos(){
        List<Hecho> todosLosHechos = gestorFuentes.buscarTodosLosHechos();
        return todosLosHechos.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String categoria, String fecha_reporte_desde, String fecha_reporte_hasta, String fecha_acontecimiento_desde, String fecha_acontecimiento_hasta, String ubicacion) {

        Filtro filtro = Filtro.of(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion);
        List<Hecho> todosLosHechosFiltrados =  gestorFuentes.buscarTodosLosHechosFiltrando(filtro);
        return todosLosHechosFiltrados.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();

    }

    @Override
    public HechoOutputDTO eliminar(Long id) {
        Hecho hechoElminado = this.hechoRepository.delete(id);
        return conversorHechoADTO.convertirHechoADTO(hechoElminado);
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDe(String tipoDeFuente) {
        List<Hecho> hechosDeFuente = gestorFuentes.buscarTodosLosHechosDe(tipoDeFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, Long idFuente) {
        List<Hecho> hechosDeFuente = gestorFuentes.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public boolean agregarConsenso(List<HechoConsensuadoDTO> listaHechosConsensuadosDTO) {
        for (HechoConsensuadoDTO hechoConsensuadoDTO : listaHechosConsensuadosDTO) {
            Hecho hechoAAgregarConsenso = hechoRepository.buscarPorId(hechoConsensuadoDTO.getIdHecho());
            if (hechoAAgregarConsenso != null) {
                hechoAAgregarConsenso.agregarConsenso(hechoConsensuadoDTO.getConsensos());
                hechoAAgregarConsenso.setModificado(true);
                hechoRepository.save(hechoAAgregarConsenso);
            } else return false;
        }
        return true;
    }

}
