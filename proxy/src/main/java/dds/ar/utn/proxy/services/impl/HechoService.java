package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.repositories.IHechosRepository;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    @Autowired
    private IHechosRepository hechosRepository;

    @Override
    public List<HechoOutputDTO> buscarTodos() {return List.of();//TODO
    }
}
