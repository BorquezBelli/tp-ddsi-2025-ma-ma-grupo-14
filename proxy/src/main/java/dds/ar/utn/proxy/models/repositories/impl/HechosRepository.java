package dds.ar.utn.proxy.models.repositories.impl;

import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechosRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;

    public HechosRepository(){this.hechos = new ArrayList<>();}//EN UN FUTURO VA A SER UNA BD

}
