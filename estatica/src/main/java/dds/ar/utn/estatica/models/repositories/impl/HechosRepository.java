package dds.ar.utn.estatica.models.repositories.impl;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.lector.LectorCSV;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public HechosRepository() {
        this.hechos = new ArrayList<>();
    }
    @Override
    public List<Hecho> findAll() {
        return this.hechos
                .stream()
                .filter(hecho -> hecho.getNuevo() == true)
                .toList();
    }

    @Override
    public Hecho findById(Long id) {
        return this.hechos
                .stream()
                .filter(hecho -> hecho.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Hecho hecho) {
        hecho.setId(idGenerator.getAndIncrement());
        hecho.setEliminado(false);
        hecho.setNuevo(true);
        this.hechos.add(hecho);
    }

    @Override
    public void mark(Long id, String marca) {
        Hecho hecho = findById(id);
        if (hecho != null) {
            switch (marca) {
                case "eliminado": hecho.setEliminado(true); break;
                case "nonuevo": hecho.setNuevo(false); break;
                default: throw new RuntimeException("Marca invalida");
            }
            this.hechos.set(id.intValue(), hecho);
        }
    }

    @Override
    public void delete(Long id) {
        if (this.findById(id).getEliminado() == true) {
            this.hechos.remove(findById(id));
        }
    }
}
