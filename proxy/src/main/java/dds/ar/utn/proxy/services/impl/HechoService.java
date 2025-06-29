package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.input.HechoConsensuadoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IGestorDeFuentes gestorFuentes;

    @Autowired
    private IConversorHechoADTO conversorHechoADTO;

    public HechoService(IHechoRepository hechoRepository,
                        IGestorDeFuentes gestorFuentes) {

        this.hechoRepository = hechoRepository;
        this.gestorFuentes = gestorFuentes;
    }


    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos(){
        List<Hecho> todosLosHechos = gestorFuentes.buscarTodosLosHechos();
        return todosLosHechos.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList(); //TODO actualizar DTO con lo de agregador.
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String nombreFuente, String categoria, String fecha_reporte_desde, String fecha_reporte_hasta, String fecha_acontecimiento_desde, String fecha_acontecimiento_hasta, String ubicacion) {

        Filtro filtro = Filtro.of(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion);
        List<Hecho> todosLosHechosFiltrados =  gestorFuentes.buscarTodosLosHechosFiltrando(nombreFuente, filtro);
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
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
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

    @Override
    public boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO) {
        gestorFuentes.buscarTodosLosHechos(); //Con eso actualizo el REPO a lo mas nuevo de metamapa y API
        Hecho hechoAChequearConsenso = Hecho.of(null,hechoAChequearConsensoDTO.getTitulo(),hechoAChequearConsensoDTO.getDescripcion(),hechoAChequearConsensoDTO.getCategoria(),hechoAChequearConsensoDTO.getLatitud(), hechoAChequearConsensoDTO.getLongitud(), hechoAChequearConsensoDTO.getFechaAcontecimiento(),null,null,null,null,null,null);
        List<Hecho> hechosIguales = hechoRepository.hechosIguales(hechoAChequearConsenso);
        if(!hechosIguales.isEmpty()){
            List<Hecho> hechoConMismoTitulo = hechoRepository.buscarPorTitulo(hechoAChequearConsenso.getTitulo());
            return hechoConMismoTitulo.stream().allMatch(hechoAChequearConsenso::esIgual);
        }else return false;

    }

}
