package dds.ar.utn.dinamica.services;

import dds.ar.utn.dinamica.models.dtos.output.ContribuyenteOutputDTO;
import dds.ar.utn.dinamica.models.entities.Contribuyente;
import org.springframework.stereotype.Service;

import java.util.List;


public interface IContribuyenteService {
    List<ContribuyenteOutputDTO> findAll();
    //Contribuyente findById(Long id);
    //Contribuyente create(Contribuyente contribuyente);
    //void delete(Long id);
}
