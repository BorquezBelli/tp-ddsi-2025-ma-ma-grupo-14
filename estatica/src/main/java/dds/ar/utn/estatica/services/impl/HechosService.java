package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.Ubicacion;
import dds.ar.utn.estatica.models.entities.fuente.EstrategiaDeLecturaCSV;
import dds.ar.utn.estatica.models.entities.fuente.Fuente;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

@Service
public class HechosService implements IHechosService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Autowired
    private ISeederService seederService;

    @Override
    public List<HechoOutputDTO> buscarTodos() {
        List<Hecho> hechos = hechosRepository.findAll();
        for (Hecho hecho : hechos) {
            hecho.setNuevo(false);
            hechosRepository.save(hecho);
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
        String extension = archivo.getOriginalFilename().substring(archivo.getOriginalFilename().lastIndexOf('.'));
        try (Scanner scanner = new Scanner(archivo.getInputStream())) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                cuenta++;
            }
        } catch (IOException e) { e.printStackTrace(); }
        if (cuenta >= 10000 && extension.equalsIgnoreCase(".csv")) {
            try {
                ResourceLoader resourceLoader = new DefaultResourceLoader();
                Resource classPathResource = resourceLoader.getResource("static.csvs");
                File file = classPathResource.getFile();
                String rutaCsvs = file.toPath().toString();
                archivo.transferTo(new File(rutaCsvs));
                return 0;
            } catch (IOException e) { e.printStackTrace(); }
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
                .fecha(LocalDate.parse(hechoInputDTO.getFecha()))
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

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        return HechoOutputDTO.builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria())
                .latitud(hecho.getLatitud())
                .longitud(hecho.getLongitud())
                .fecha(hecho.getFecha().toString())
                .id(hecho.getId())
                .tipoContenidoMultimedia(hecho.getTipoContenidoMultimedia().toString())
                .path(hecho.getPath())
                .build();
    }
}
