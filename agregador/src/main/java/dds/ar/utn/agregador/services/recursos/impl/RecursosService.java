package dds.ar.utn.agregador.services.recursos.impl;

import dds.ar.utn.agregador.models.dto.outputs.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Provincia;
import dds.ar.utn.agregador.models.repositories.*;
import dds.ar.utn.agregador.services.recursos.IRecursosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecursosService implements IRecursosService {

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IProvinciaRepository provinciaRepository;

    @Autowired
    private IMunicipioRepository municipioRepository;

    @Autowired
    private ICiudadRepository ciudadRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    public RecursosService() {
        //todo integracion a GEOREF
    }

    @Override
    public CategoriasDTO getCategorias() {
        return new CategoriasDTO(categoriaRepository.findAll().stream().map(Categoria::getNombre).toList());
    }

    @Override
    public ProvinciasDTO getProvincias() {
        return new ProvinciasDTO(provinciaRepository.findAll().stream().map(Provincia::getNombre).toList());
    }

    @Override
    public MunicipiosDTO getMunicipios() {
        return new MunicipiosDTO(municipioRepository.findAll().stream().map(Municipio::getNombre).toList());
    }

    @Override
    public CiudadesDTO getCiudades() {
        return new CiudadesDTO(ciudadRepository.findAll().stream().map(Ciudad::getNombre).toList());
    }

    @Override
    public ListaFuentesDTO getFuentes() {
        return new ListaFuentesDTO(fuenteRepository.findAll().stream().map(f->{

           return new FuenteDTO(f.getId(),f.getUrl(),f.getTipo().toString());

        }).toList());
    }

    @Override
    public OrigenesDTO getOrigenes() {
        return new OrigenesDTO(List.of("DATASET", "CONTRIBUYENTE", "METAMAPA", "API_EXTERNA"));
    }
}
