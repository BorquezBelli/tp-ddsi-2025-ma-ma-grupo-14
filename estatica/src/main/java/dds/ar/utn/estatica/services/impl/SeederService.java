package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeederService implements ISeederService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Override
    public void inicializar() {
        Hecho hecho = new Hecho();
        Hecho hecho2 = new Hecho();
        Hecho hecho3 = new Hecho();
        Hecho hecho4 = new Hecho();

        this.hechosRepository.save(hecho);
        this.hechosRepository.save(hecho2);
        this.hechosRepository.save(hecho3);
        this.hechosRepository.save(hecho4);
    }

    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        return null;
    }
}
