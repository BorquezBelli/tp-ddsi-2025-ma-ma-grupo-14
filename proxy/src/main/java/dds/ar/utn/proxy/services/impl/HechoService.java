package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.ICategoriaService;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IGestorDeFuentes gestorFuentes;
    private final ICategoriaService categoriaService;

    @Autowired
    private IConversorHechoADTO conversorHechoADTO;
    @Autowired
    private IConversorDTOAHecho conversorDTOAHecho;

    public HechoService(IHechoRepository hechoRepository,
                        IGestorDeFuentes gestorFuentes,
                        ICategoriaService categoriaService) {

        this.hechoRepository = hechoRepository;
        this.gestorFuentes = gestorFuentes;
        this.categoriaService = categoriaService;
    }

    //REVISAR
    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos(){
        List<HechoServiciosExternosDTO> todosLosHechosServiciosExternosDTO = gestorFuentes.buscarTodosLosHechos();
        List<Hecho> hechos = todosLosHechosServiciosExternosDTO.stream().map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, categoriaService.normalizarCategoria(dto.getCategoria()))).toList();
        hechos.stream().map(hecho -> hechoRepository.persistirHecho(hecho))
                .filter(hecho -> !hecho.getEliminado())
                .filter(Hecho::getModificado);

        this.setearComoNoModificados(hechos);

        return hechos.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String nombreFuente, String categoria, String fecha_reporte_desde, String fecha_reporte_hasta, String fecha_acontecimiento_desde, String fecha_acontecimiento_hasta, String ubicacion) {

        Filtro filtro = Filtro.of(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion);
        List<Hecho> todosLosHechosFiltrados =  gestorFuentes.buscarTodosLosHechosFiltrando(nombreFuente, filtro);
        this.setearComoNoModificados(todosLosHechosFiltrados);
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
        this.setearComoNoModificados(hechosDeFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        List<Hecho> hechosDeFuente = gestorFuentes.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente);
        this.setearComoNoModificados(hechosDeFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }


    @Override
    public boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO) {
        gestorFuentes.buscarTodosLosHechos(); //Con eso actualizo el REPO a lo mas nuevo de metamapa y API
        Hecho hechoAChequearConsenso = Hecho.of(null,hechoAChequearConsensoDTO.getTitulo(),hechoAChequearConsensoDTO.getDescripcion(),hechoAChequearConsensoDTO.getCategoria(),hechoAChequearConsensoDTO.getLatitud(), hechoAChequearConsensoDTO.getLongitud(), hechoAChequearConsensoDTO.getFechaAcontecimiento(),null,null,null,null,null,null,null);
        List<Hecho> hechosIguales = hechoRepository.hechosIguales(hechoAChequearConsenso);
        if(!hechosIguales.isEmpty()){
            List<Hecho> hechoConMismoTitulo = hechoRepository.buscarPorTitulo(hechoAChequearConsenso.getTitulo());
            return hechoConMismoTitulo.stream().allMatch(hechoAChequearConsenso::esIgual);
        }else return false;

    }

    private void setearComoNoModificados(List<Hecho> hechos){
        hechos.stream().peek(hecho -> hecho.setModificado(false));
        hechos.stream().map(hechoRepository::persistirHecho);
    }

}
