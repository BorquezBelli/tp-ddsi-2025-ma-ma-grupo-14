package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.services.IFuenteServiceForHechoService;
import dds.ar.utn.agregador.services.IFuenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuenteService implements IFuenteService, IFuenteServiceForHechoService {

    @Autowired
    private IFuenteRepository fuenteRepository;


    @Override
    public Fuente findFuenteById(Long id) {
        return fuenteRepository.findById(id);
    }
}
