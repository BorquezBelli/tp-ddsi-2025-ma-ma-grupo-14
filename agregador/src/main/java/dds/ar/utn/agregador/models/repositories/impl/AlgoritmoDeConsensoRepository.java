package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.IAlgoritmoDeConsenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.AlgoritmoAbsoluta;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.AlgoritmoMayoriaSimple;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.AlgoritmoMultiplesMenciones;
import dds.ar.utn.agregador.models.repositories.IAlgoritmoDeConsensoRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AlgoritmoDeConsensoRepository implements IAlgoritmoDeConsensoRepository {

    private final HashMap<Consenso, IAlgoritmoDeConsenso> consensos;

    public AlgoritmoDeConsensoRepository() {
        AlgoritmoAbsoluta algoritmoAbsoluta = new AlgoritmoAbsoluta();
        AlgoritmoMayoriaSimple algoritmoMayoria = new AlgoritmoMayoriaSimple();
        AlgoritmoMultiplesMenciones algoritmoMultiples = new AlgoritmoMultiplesMenciones();

        consensos = new HashMap<>();
        consensos.put(Consenso.ABSOLUTA,algoritmoAbsoluta);
        consensos.put(Consenso.MAYORIASIMPLE,algoritmoMayoria);
        consensos.put(Consenso.MULTIPLESMENCIONES,algoritmoMultiples);

    }

    @Override
    public IAlgoritmoDeConsenso getAlgoritmoDeConsenso(Consenso consenso) {
        return consensos.get(consenso);
    }

    @Override
    public List<IAlgoritmoDeConsenso> findAll() {
        return new ArrayList<>(consensos.values());
    }
}
