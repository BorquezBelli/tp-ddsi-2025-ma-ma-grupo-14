package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.entities.fuente.EstrategiaDeLecturaCSV;
import dds.ar.utn.estatica.models.entities.fuente.Fuente;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.lector.LectorCSV;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Service
public class SeederService implements ISeederService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Override
    public void inicializar() throws IOException {
        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource classPathResource = resourceLoader.getResource("static.csvs");

        File file = classPathResource.getFile();
        File[] files = Objects.requireNonNull(file.listFiles());
        String parent = file.toPath().toString();
        Fuente[] fuentes = new Fuente[files.length];

        for (int i = 0; i < files.length; i++) {
            String filename = files[i].getName();
            fuentes[i].setNombre(filename.substring(0, filename.lastIndexOf('.')));
            fuentes[i].setArchivo(parent+"/"+filename);
            fuentes[i].cambiarEstrategia(new EstrategiaDeLecturaCSV());
            List<Hecho> leidos = fuentes[i].leerArchivo();
            for (Hecho h : leidos) {
                h.setPath(fuentes[i].getArchivo());
                hechosRepository.save(h);
            }
        }
    }

}
