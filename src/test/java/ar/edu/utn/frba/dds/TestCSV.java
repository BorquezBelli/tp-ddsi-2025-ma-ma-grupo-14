package ar.edu.utn.frba.dds;

import ar.edu.utn.frba.dds.entities.administrador.Administrador;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstaticaFactory;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.CategoriaFactory;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import ar.edu.utn.frba.dds.entities.usuario.Visualizador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;

public class TestCSV {
    private FuenteEstatica fuente;
    private Administrador administrador;
    private Set<Hecho> hechosImportados;
    private Hecho hechoAverificar;

@Test
@DisplayName("2 Importacion de hechos por CSV")
public void importarHechosPorCSV(){
    this.fuente= FuenteEstaticaFactory.crearFuenteEstaticaPorCSV("Una fuente","src/test/java/ar/edu/utn/frba/dds/resource/prueba.csv");
    this.administrador = new Administrador("Administrador");
    hechosImportados = administrador.importarHechos(fuente);
    hechosImportados.forEach(Hecho::mostrarse);
    }
}
