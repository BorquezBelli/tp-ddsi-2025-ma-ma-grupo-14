package dds.ar.utn.estatica.models.entities.lector;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.Ubicacion;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LectorCSV implements ILector {

    public static List<String> parserCSV(String linea, char delimitador, char subdivision){
        List<String> camposAretornar = new ArrayList<>();
        Integer i = 0;
        Integer inicio;
        while(i<linea.length()){
            if(linea.charAt(i)==subdivision){
                inicio=++i;
                while(linea.charAt(i)!=subdivision){i++;}
                camposAretornar.add(linea.substring(inicio,i));
                i++;
            } else if(linea.charAt(i)==delimitador){i++;}
            else {
                inicio=i;
                while(linea.charAt(i)!=delimitador && i!=linea.length()-1){i++;}
                if(i+1==linea.length()){i++;}
                camposAretornar.add(linea.substring(inicio,i));
                i++;
            }
        }
        return camposAretornar;
    }

    public List<Hecho> obtenerHechos(String direccionArchivo) {
        List<Hecho> hechosAretornar = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(direccionArchivo))) { //estructura para procesar CSVs
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String lineaCSV = scanner.nextLine();
                List<String> hechosCSV = LectorCSV.parserCSV(lineaCSV,',','\"');
                String tituloHecho = hechosCSV.get(0);
                String descripcionHecho = hechosCSV.get(1);
                String categoriaHecho = hechosCSV.get(2);
                Double latitudHecho = Double.parseDouble(hechosCSV.get(3));
                Double longitudHecho = Double.parseDouble(hechosCSV.get(4));
                Ubicacion ubicacionHecho = new Ubicacion(latitudHecho,longitudHecho);
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate fechaHecho = LocalDate.parse(hechosCSV.get(5),formatoFecha);
                Hecho hechoAgregado = Hecho.builder()
                        .titulo(tituloHecho)
                        .descripcion(descripcionHecho)
                        .categoria(categoriaHecho)
                        .ubicacion(ubicacionHecho)
                        .fecha(fechaHecho)
                        .build();
                hechosAretornar.add(hechoAgregado);
            }
        } catch (FileNotFoundException e) { throw new RuntimeException(e); }
        return hechosAretornar;
    }
}