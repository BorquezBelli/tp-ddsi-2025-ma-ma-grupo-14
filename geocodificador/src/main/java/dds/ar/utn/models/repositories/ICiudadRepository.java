package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICiudadRepository extends JpaRepository<Ciudad, Long> {

    List<Ciudad> findByMunicipioId(String idMunicipio);

}
