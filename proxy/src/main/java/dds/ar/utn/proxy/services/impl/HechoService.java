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

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos() {
        List<HechoServiciosExternosDTO> externos = gestorFuentes.buscarTodosLosHechos();

        externos.forEach(dto -> {
            Hecho nuevo = conversorDTOAHecho.convertirDTOAHecho(dto, categoriaService.normalizarCategoria(dto.getCategoria()));

            hechoRepository.findById(nuevo.getIdSistema()).ifPresent(existente -> {
                nuevo.setEliminado(Boolean.TRUE.equals(existente.getEliminado()));});
            hechoRepository.save(nuevo);
        });

        return hechoRepository.findByEliminado(false).stream()
                .map(conversorHechoADTO::convertirHechoADTO)
                .toList();
    }


    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String nombreFuente, String categoria, String fecha_reporte_desde, String fecha_reporte_hasta, String fecha_acontecimiento_desde, String fecha_acontecimiento_hasta, String ubicacion) {

        Filtro filtro = Filtro.of(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion);
        List<Hecho> todosLosHechosFiltrados =  gestorFuentes.buscarTodosLosHechosFiltrando(nombreFuente, filtro);
        return todosLosHechosFiltrados.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();

    }

    @Override
    public HechoOutputDTO eliminar(String id) {
        Hecho hechoAEliminar = this.hechoRepository.findById(id).orElse(null);
        hechoAEliminar.setEliminado(true);
        return conversorHechoADTO.convertirHechoADTO(hechoAEliminar);
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDe(String tipoDeFuente) {
        return List.of();
    }

    /*
    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDe(String tipoDeFuente) {
        List<Hecho> hechosDeFuente = gestorFuentes.buscarTodosLosHechosDe(tipoDeFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }
    */

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente){
        return List.of();
    }
    /*
    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        List<Hecho> hechosDeFuente = gestorFuentes.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente);
        this.setearComoNoModificados(hechosDeFuente);
        return hechosDeFuente.stream().map(this.conversorHechoADTO::convertirHechoADTO).toList();
    }
     */


    @Override
    public boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO) {
        this.buscarTodosLosHechos(); //Con eso actualizo el REPO a lo mas nuevo de metamapa y API
        Hecho hechoAChequearConsenso = Hecho.of(null,hechoAChequearConsensoDTO.getTitulo(),hechoAChequearConsensoDTO.getDescripcion(),categoriaService.normalizarCategoria(hechoAChequearConsensoDTO.getCategoria()),hechoAChequearConsensoDTO.getLatitud(), hechoAChequearConsensoDTO.getLongitud(), hechoAChequearConsensoDTO.getFechaAcontecimiento(),null,null,null,null);
        List<Hecho> hechosIguales = this.hechosIguales(hechoAChequearConsenso);
        if(!hechosIguales.isEmpty()){
            List<Hecho> hechoConMismoTitulo = this.buscarPorTitulo(hechoAChequearConsenso.getTitulo());
            return hechoConMismoTitulo.stream().allMatch(hechoAChequearConsenso::esIgual);
        }else return false;
    }

    public List<Hecho> hechosIguales(Hecho hechoAChequearConsenso) {
        return hechoRepository.findAllByTituloAndDescripcionAndCategoriaAndLatitudAndLongitudAndFechaAcontecimiento(
                hechoAChequearConsenso.getTitulo(), hechoAChequearConsenso.getDescripcion(), hechoAChequearConsenso.getCategoria(), hechoAChequearConsenso.getLatitud(), hechoAChequearConsenso.getLongitud(), hechoAChequearConsenso.getFechaAcontecimiento());
    }


    public List<Hecho> buscarPorTitulo(String titulo) {
        return hechoRepository.findAllByTitulo(titulo);
    }
}
