package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.Ubicacion;
import dds.ar.utn.estatica.models.entities.fuente.EstrategiaDeLecturaCSV;
import dds.ar.utn.estatica.models.entities.fuente.Fuente;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.IHechosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

@Service
public class HechosService implements IHechosService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Override
    public List<HechoOutputDTO> buscarTodos() {
        List<Hecho> hechos = hechosRepository.findAll();
        for (Hecho hecho : hechos) {
            if(hecho.getNuevo()) {
                hecho.setNuevo(false);
                hechosRepository.save(hecho);
            }
        }
        return hechos
                .stream()
                .filter(hecho -> hecho.getEliminado() == false)
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public Integer cargarArchivoCSV(MultipartFile archivo) {
        Integer cuenta = 0;
        String nombreArchivo =  archivo.getOriginalFilename();
        String extension = nombreArchivo.substring(archivo.getOriginalFilename().lastIndexOf('.'));
        try (Scanner scanner = new Scanner(archivo.getInputStream())) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                cuenta++;
            }
        } catch (IOException e) { e.printStackTrace(); }
        if (cuenta >= 10000 && extension.equalsIgnoreCase(".csv")) {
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
        return 1;
    }

    @Override
    public HechoOutputDTO buscarPorId(Long id) {
        Hecho hecho = this.hechosRepository.findById(id).get();
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        Hecho hecho = Hecho.builder()
                .titulo(hechoInputDTO.getTitulo())
                .descripcion(hechoInputDTO.getDescripcion())
                .categoria(hechoInputDTO.getCategoria())
                .ubicacion(new Ubicacion(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud()))
                .fechaAcontecimiento(LocalDate.parse(hechoInputDTO.getFechaAcontecimiento()))
                .fechaReporte(LocalDateTime.now())
                .nuevo(true)
                .eliminado(false)
                .build();
        this.hechosRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void eliminar(Long id) {
        Hecho hecho = this.hechosRepository.findById(id).get();
            hecho.setEliminado(true);
            this.hechosRepository.save(hecho);
    }

    @Override
    public Boolean evaluarConsenso(HechoInputDTO hechoConsenso) {
        List<Hecho> hechos;
        hechos = this.hechosRepository.findAll();
        for (Hecho h : hechos) {
            if (Objects.equals(h.getTitulo(), hechoConsenso.getTitulo()) &&
                    Objects.equals(h.getDescripcion(), hechoConsenso.getDescripcion()) &&
                    Objects.equals(h.getCategoria(), hechoConsenso.getCategoria()) &&
                    h.getLatitud() == hechoConsenso.getLatitud() &&
                    h.getLongitud() == hechoConsenso.getLongitud() &&
                    h.getFechaAcontecimiento().toString().equals(hechoConsenso.getFechaAcontecimiento())) {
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
                .id(String.valueOf(hecho.getId()))
                .build();
    }
}
