package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


public class FuenteMemoryRepository implements IFuenteRepository {

    private final List<Fuente> fuentes;


   public FuenteMemoryRepository(){
        fuentes=new ArrayList<>();
    }

    @Override
    public void agregarFuente(Fuente fuente){
        fuentes.add(fuente);
    }

    @Override
    public Fuente findById(Long id){
        return fuentes.stream().filter(f -> f.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void delete(Fuente fuente){
        fuentes.remove(fuente);
    }

    @Override
    public List<Fuente> findAll(){
        return fuentes;
    }

    @Override
    public List<Fuente> findByTipoDeFuente(TipoDeFuente tipoDeFuente) {
        return fuentes.stream().filter(fuente->fuente.getTipo()==tipoDeFuente).toList();
    }
}
