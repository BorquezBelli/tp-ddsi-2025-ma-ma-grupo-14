package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.services.IDesastresNaturalesAPIService;
import dds.ar.utn.proxy.services.IHechoService;
import dds.ar.utn.proxy.services.IMetaMapaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IDesastresNaturalesAPIService apiService;
    private final IMetaMapaService metaMapaService;

    public HechoService(IDesastresNaturalesAPIService apiService, IMetaMapaService metaMapaService) {
        this.apiService = apiService;
        this.metaMapaService = metaMapaService;
    }

    @Override
    public List<HechoOutputDTO> buscarTodos(){
        return apiService.obtenerTodos();
    }
}
