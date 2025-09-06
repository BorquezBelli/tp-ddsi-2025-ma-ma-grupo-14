package dds.ar.utn.models.entities.Repositories;

import dds.ar.utn.models.entities.SolicitudDeEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ISolicitudDeEliminacionRepository extends JpaRepository<SolicitudDeEliminacion, Long> {

    @Query("select count(s) from SolicitudDeEliminacion s where s.esSpam = true")
    long contarSpam();
}
