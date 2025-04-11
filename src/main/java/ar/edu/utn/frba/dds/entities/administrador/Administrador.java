package ar.edu.utn.frba.dds.entities.administrador;

import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import lombok.Getter;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Administrador {
    @Getter
    private String nombre;
    public Coleccion crearColeccion(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia){
        Coleccion coleccionCreada = new Coleccion(titulo, descripcion, fuente, criterioDePertenencia, this);
        return coleccionCreada;
    };
    public List<Hecho> importarHechos(Fuente fuenteImportadora){return new ArrayList<>();} //TODO: importar desde CSV (donde se guarda?);
    public Boolean solicitudDeEliminacionAceptada(SolicitudDeEliminacion solicitudAevaluar, Boolean aceptacion){return aceptacion;};

    public List<Hecho> retornarHechosDeFuente(Fuente fuente) {
        String direccion = fuente.getUbicacionArchivo();
        List<Hecho> hechosAretornar = new ArrayList<>();

        List<List<String>> filas = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(direccion))) { //estructura provisoria para procesar CSVs
            while (scanner.hasNextLine()) {
                List<String> campos = new ArrayList<String>();
                try (Scanner scannerFilas = new Scanner(scanner.nextLine())) {
                    scannerFilas.useDelimiter("[^ ],[^ ]");
                    while (scannerFilas.hasNext()) {
                        campos.add(scannerFilas.next());
                    }
                }
                filas.add(campos);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int cantFilas = filas.size();
        for (int i = 0; i < cantFilas; i++) {
            Categoria categoriaHecho = new Categoria(filas.get(i).get(2));
            Ubicacion ubicacionHecho = new Ubicacion(filas.get(i).get(3),filas.get(i).get(4));
            LocalDate fechaHecho = LocalDate.parse(filas.get(i).get(5));
            Hecho hechoAgregado = new Hecho(filas.get(i).get(0),filas.get(i).get(1),categoriaHecho,ubicacionHecho,fechaHecho);
            hechosAretornar.add(hechoAgregado);
        }

        return hechosAretornar; //TODO: Leer los hechos de la fuente CSV y retornarlos para usos posteriores
        //Retornar hechos de la fuente
    };
    public Administrador(String nombre) {
        this.nombre = nombre;
    }
}
