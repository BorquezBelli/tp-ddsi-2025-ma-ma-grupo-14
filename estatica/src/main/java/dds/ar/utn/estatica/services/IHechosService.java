package dds.ar.utn.estatica.services;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IHechosService {
    public List<HechoOutputDTO> buscarTodos();

    public Integer cargarArchivoCSV(MultipartFile archivo);

    public HechoOutputDTO buscarPorId(Long id);

    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);

    void eliminar(Long id);

    public Boolean evaluarConsenso(HechoInputDTO hechoConsenso);

}