package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.fuente.EstrategiaDeLecturaCSV;
import dds.ar.utn.estatica.models.entities.fuente.Fuente;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

@Service
public class HechosService implements IHechosService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Autowired
    private INormalizador normalizador;

    @Override
    public List<HechoOutputDTO> buscarTodos() {
        List<Hecho> hechos = hechosRepository.findAll();
        List<Hecho> hechosNuevos = hechos.stream().filter(hecho -> hecho.getNuevo().equals(Boolean.TRUE)).toList();
        for (Hecho hecho : hechos) {
            if(hecho.getNuevo()) {
                hecho.setNuevo(false);
                hechosRepository.save(hecho);
            }
        }
        return hechosNuevos
                .stream()
                .filter(hecho -> hecho.getEliminado() == false)
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public Integer cargarArchivoCSV(MultipartFile archivo) {
        String nombreArchivo =  archivo.getOriginalFilename();
            Fuente fuente = new Fuente();
            fuente.setNombre(nombreArchivo.substring(0, nombreArchivo.lastIndexOf('.')));
            fuente.setArchivo(archivo);
            fuente.cambiarEstrategia(new EstrategiaDeLecturaCSV());
            List<Hecho> leidos = fuente.leerArchivo();
            for (Hecho h : leidos) {
                h.setNuevo(true);
                h.setEliminado(false);
                hechosRepository.save(h);
            }
            return 0;
    }

    @Override
    public HechoOutputDTO buscarPorId(String id) {
        Hecho hecho = this.hechosRepository.findById(id).get();
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void eliminar(String id) {
        Hecho hecho = this.hechosRepository.findById(id).get();
            hecho.setEliminado(true);
            this.hechosRepository.save(hecho);
    }

    @Override
    public Boolean evaluarConsenso(HechoInputDTO hechoConsenso) {
        List<Hecho> hechos;
        hechos = this.hechosRepository.findAll();
        for (Hecho h : hechos) {
            if (Objects.equals(normalizador.normalizar(h.getTitulo()),normalizador.normalizar( hechoConsenso.getTitulo())) &&
                    //Objects.equals(normalizador.normalizar(h.getDescripcion()), normalizador.normalizar(hechoConsenso.getDescripcion())) && descomento para que no sea tan restrictivo
                    Objects.equals(normalizador.normalizar(h.getCategoria()), normalizador.normalizar(hechoConsenso.getCategoria())) &&
                    //( (hechoConsenso.getLatitud() == null) || h.getLatitud() == hechoConsenso.getLatitud() )&& limito para que sea menos restrictivo
                    //( (hechoConsenso.getLongitud() == null) || h.getLongitud() == hechoConsenso.getLongitud() )&& limito para que sea menos restrictivo
                    h.getFechaAcontecimiento().isEqual(normalizador.normalizarFecha(hechoConsenso.getFechaAcontecimiento()).toLocalDate())) {
                return true;
            }
        }
        return false;
    }

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        return HechoOutputDTO.builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria())
                .latitud(hecho.getLatitud())
                .longitud(hecho.getLongitud())
                .fechaAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .fechaReporte(hecho.getFechaReporte().toString())
                .id(hecho.getId())
                .tipoDeOrigen("DATASET")
                .build();
    }
}
