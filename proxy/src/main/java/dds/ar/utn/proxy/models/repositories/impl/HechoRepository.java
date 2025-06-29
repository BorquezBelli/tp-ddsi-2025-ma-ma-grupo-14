package dds.ar.utn.proxy.models.repositories.impl;

import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class HechoRepository implements IHechoRepository {
    private final List<Hecho> hechos;
    private Long ultimoId = 0L; //No me preocupa mucho la logica, en un futuro el ID lo va a poner la BD

    public HechoRepository(){this.hechos = new ArrayList<>();}

    @Override
    public Hecho findByIDFuente(String id) { //CAMBIAR NOMBRE
        return hechos.stream().filter(hecho -> hecho.getIdDeLaFuente().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Hecho save(Hecho hecho) {
        hechos.add(hecho);
        return hecho;
    }

    //Por ahora creo que no tiene sentido esta funcion ya que si agarro los hechos del repo lo que puede pasar es que esten desactualizador.
    @Override
    public List<Hecho> findAll() {
        return this.hechos;
    }

    @Override
    public Hecho buscarPorId(Long id) {
        return hechos.stream().filter(hecho -> Objects.equals(hecho.getIdSistema(), id)).findFirst().orElse(null);
    }

    //POR AHORA A ESTA FUNCION SE ESTA LLEGANDO DE FORMA SECUENCIAL, ES DECIR NO VA A PASAR QUE DOS HECHOS LLEGUEN AL MISMO TIEPMO,
    //PERO ESTAR ATENTO A SI LLEGO A IMPLEMENTAR PARALELISMO Y AHI NECESITO HACER UN ATOMIC O ALGO ASI
    @Override
    public Hecho persistirHecho(Hecho hecho) { //CAMBIAR NOMBRE
        Hecho hechoEnRepository = findByIDFuente(hecho.getIdDeLaFuente());

        if (hechoEnRepository == null) {
            hecho.setIdSistema(++ultimoId);  // Generación del ID
            return save(hecho);
        }else{
            return actualizarHechoExistente(hechoEnRepository, hecho);
        }
    }

    private Hecho actualizarHechoExistente(Hecho hechoEnRepository, Hecho hechoConNuevosDatos){

        if(hechoEnRepository.fueActualizado(hechoConNuevosDatos)){

            hechoEnRepository.setTitulo(hechoConNuevosDatos.getTitulo());
            hechoEnRepository.setDescripcion(hechoConNuevosDatos.getDescripcion());
            hechoEnRepository.setCategoria(hechoConNuevosDatos.getCategoria());
            hechoEnRepository.setLatitud(hechoConNuevosDatos.getLatitud());
            hechoEnRepository.setLongitud(hechoConNuevosDatos.getLongitud());
            hechoEnRepository.setFechaAcontecimiento(hechoConNuevosDatos.getFechaAcontecimiento());
            hechoEnRepository.setFechaReporte(hechoConNuevosDatos.getFechaReporte());
            hechoEnRepository.setTipoContenidoMultimedia(hechoConNuevosDatos.getTipoContenidoMultimedia());
            hechoEnRepository.setPath(hechoConNuevosDatos.getPath());
            hechoEnRepository.setModificado(true);

        }

        return save(hechoEnRepository);
    }

    @Override
    public Hecho delete(Long id) {
        Hecho hechoAEliminar =  hechos.stream().filter(hecho -> Objects.equals(hecho.getIdSistema(), id)).findFirst().orElse(null);
        hechoAEliminar.setEliminado(true);
        this.save(hechoAEliminar);
        return hechoAEliminar;
    }

    @Override
    public List<Hecho> hechosIguales(Hecho hechoAChequearConsenso) {
        return hechos.stream().filter(hecho -> hecho.esIgual(hechoAChequearConsenso)).toList();
    }

    @Override
    public List<Hecho> buscarPorTitulo(String titulo) {
        return hechos.stream().filter(hecho -> hecho.getTitulo().equals(titulo)).toList();
    }
}

