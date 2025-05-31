package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;
import dds.ar.utn.proxy.models.fuentes.IFuenteMetamapa;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final List<IFuenteBase> fuentesBase;
    private final IFuenteMetamapa fuenteMetamapa;
    private final IConversorHechoADTO conversorHechoADTO;

    public HechoService(IHechoRepository hechoRepository,
                        List<IFuenteBase> fuentesBase,
                        IFuenteMetamapa fuenteMetamapa,
                        IConversorHechoADTO conversorHechoADTO) {

        this.hechoRepository = hechoRepository;
        this.fuentesBase = fuentesBase;
        this.fuenteMetamapa = fuenteMetamapa;
        this.conversorHechoADTO = conversorHechoADTO;
    }


    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos(){
        List<Hecho> todosLosHechos = fuentesBase.stream().flatMap(fuente -> fuente.buscarTodosLosHechos().stream()).toList();
        return todosLosHechos.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String categoria,
                                                              String fecha_reporte_desde,
                                                              String fecha_reporte_hasta,
                                                              String fecha_acontecimiento_desde,
                                                              String fecha_acontecimiento_hasta,
                                                              String ubicacion) {

        Filtro filtro = Filtro.of(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion);
        List<Hecho> todosLosHechosFiltrados =  this.fuenteMetamapa.buscarTodosLosHechosFiltrando(filtro);
        return todosLosHechosFiltrados.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();

    }

    @Override
    public HechoOutputDTO eliminar(Long id) {
        Hecho hechoElminado = this.hechoRepository.delete(id);
        return conversorHechoADTO.convertirHechoADTO(hechoElminado);
    }

}
