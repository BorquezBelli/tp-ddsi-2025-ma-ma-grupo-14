package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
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


    private void actualizarRepo() {
        List<HechoServiciosExternosDTO> externos = gestorFuentes.buscarTodosLosHechos();

        externos.forEach(dto -> {
            Hecho nuevo = conversorDTOAHecho.convertirDTOAHecho(dto, categoriaService.normalizarCategoria(dto.getCategoria()));

            hechoRepository.findById(nuevo.getIdSistema()).ifPresent(existente -> {
                nuevo.setEliminado(Boolean.TRUE.equals(existente.getEliminado()));});
            hechoRepository.save(nuevo);
        });
    }




    @Override
    public HechoOutputDTO buscarHecho(String id) {
        this.actualizarRepo();
        Hecho hecho = hechoRepository.findById(id).orElse(null);
        if (hecho != null) {
            return conversorHechoADTO.convertirHechoADTO(hecho); //TODO ACTUALIZAR ESTE CONVERSOR, ESTA DESACTUALIZADO
        }
        return null;
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeMetamapa() {
        return List.of();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosActualizadosEn(String fecha) {
        return List.of();
    }

    @Override
    public void eliminar(String id) {
        this.actualizarRepo();
        Hecho hechoAEliminar =  hechoRepository.findById(id).orElse(null);
        if (hechoAEliminar != null) {
            hechoAEliminar.setEliminado(true);
            hechoRepository.save(hechoAEliminar);
        }
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosActualizables() {
        this.actualizarRepo();
        List<Hecho> hechosApiExterna = hechoRepository.findByOrigenAndEliminadoFalse("API_EXTERNA");
        return hechosApiExterna.stream().map(hecho -> conversorHechoADTO.convertirHechoADTO(hecho)).toList();
    }


    @Override
    public boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO) {
        this.actualizarRepo(); //Con eso actualizo el REPO a lo mas nuevo de metamapa y API
        Hecho hechoAChequearConsenso = Hecho.of(null,hechoAChequearConsensoDTO.getTitulo(),hechoAChequearConsensoDTO.getDescripcion(),categoriaService.normalizarCategoria(hechoAChequearConsensoDTO.getCategoria()),hechoAChequearConsensoDTO.getLatitud(),hechoAChequearConsensoDTO.getLongitud(),hechoAChequearConsensoDTO.getFechaAcontecimiento(),null,null,null,null,null);
        List<Hecho> hechosIguales = this.hechosIguales(hechoAChequearConsenso);
        if(!hechosIguales.isEmpty()){
            List<Hecho> hechoConMismoTitulo = this.buscarPorTitulo(hechoAChequearConsenso.getTitulo());
            return hechoConMismoTitulo.stream().allMatch(hechoAChequearConsenso::esIgual);
        }else return false;
    }

    public List<Hecho> hechosIguales(Hecho hechoAChequearConsenso) {
        return hechoRepository.findAllByTituloAndDescripcionAndCategoriaAndLatitudAndLongitudAndFechaAcontecimientoAndEliminadoFalse(
                hechoAChequearConsenso.getTitulo(), hechoAChequearConsenso.getDescripcion(), hechoAChequearConsenso.getCategoria(), hechoAChequearConsenso.getLatitud(), hechoAChequearConsenso.getLongitud(), hechoAChequearConsenso.getFechaAcontecimiento());
    }


    public List<Hecho> buscarPorTitulo(String titulo) {
        return hechoRepository.findAllByTituloAndEliminadoFalse(titulo);
    }
}
