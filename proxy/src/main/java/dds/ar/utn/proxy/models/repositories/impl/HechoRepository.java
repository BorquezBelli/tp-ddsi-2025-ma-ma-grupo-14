package dds.ar.utn.proxy.models.repositories.impl;

import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class HechoRepository implements IHechoRepository {
    private final List<Hecho> hechos = new ArrayList<>();
    private Long ultimoId = 0L; //No me preocupa mucho la logica, en un futuro el ID lo va a poner la BD

    @Override
    public boolean existsByIdOriginalAndFuente(String id) {
        return hechos.stream().anyMatch(hecho -> hecho.getIdFuente().equals(id));
    }

    @Override
    public void save(Hecho hecho) {
        hechos.add(hecho);
    }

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
    public Hecho persistirSiNoExiste(Hecho hecho) {
        if (!existsByIdOriginalAndFuente(hecho.getIdFuente())) {
            hecho.setIdSistema(++ultimoId);  // Generación del ID
            hechos.add(hecho);
        }
        return hecho;
    }

    @Override
    public boolean delete(Long id) {
        return hechos.stream()
                .filter(hecho -> Objects.equals(hecho.getIdSistema(), id))
                .findFirst()
                .map(hecho -> {
                    hecho.setEliminado(true);
                    return true;
                })
                .orElse(false);
    }
}

