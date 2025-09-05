package dds.ar.utn.agregador.models.repositories.impl;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;


public class FuenteMemoryRepository {


    private final List<Fuente> fuentes;
    public FuenteMemoryRepository(){
        fuentes=new ArrayList<>();
    }


    public void agregarFuente(Fuente fuente){
        fuentes.add(fuente);
    }

    public Fuente findById(Long id){
        return fuentes.stream().filter(f -> f.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(Fuente fuente){
        fuentes.remove(fuente);
    }

    public List<Fuente> findAll(){
        return fuentes;
    }

    public List<Fuente> findByTipoDeFuente(TipoDeFuente tipoDeFuente) {
        return fuentes.stream().filter(fuente->fuente.getTipo()==tipoDeFuente).toList();
    }


}
