package dds.ar.utn.models.repositories;

import dds.ar.utn.models.entities.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IMunicipioRepository extends JpaRepository<Municipio, Long> {


    List<Municipio> findByProvinciaId(String idProvincia);
}
