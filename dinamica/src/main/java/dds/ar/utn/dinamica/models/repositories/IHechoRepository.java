package dds.ar.utn.dinamica.models.repositories;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
@Repository
public interface IHechoRepository extends JpaRepository<Hecho, String> {
    List<Hecho> findAllByContribuyenteIdAndActivoEquals(Long contribuyenteId, Boolean activo);
}
