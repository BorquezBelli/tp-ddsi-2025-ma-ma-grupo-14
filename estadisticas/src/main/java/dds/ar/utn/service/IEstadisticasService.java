package dds.ar.utn.service;

import com.example.demo.models.dtos.Output.CategoriaOutputDTO;
import com.example.demo.models.dtos.Output.HoraOutputDTO;
import com.example.demo.models.dtos.Output.ProvinciaOutputDTO;
import com.example.demo.models.dtos.Output.SolicitudEliminacionSpamDTO;
import org.springframework.stereotype.Service;

@Service
public interface IEstadisticasService {

    String buscarProvinciaConMasHechosDeColeccion(String id);
    String buscarCategoriaConMasHechos();
    String buscarProvinciaConMasHechosDeCategoria(String categoria);
    String buscarHoraConMasHechosDeCategoria(String categoria);
    String buscarCantidadDeSolicitudesDeEliminacionSpam();
}
