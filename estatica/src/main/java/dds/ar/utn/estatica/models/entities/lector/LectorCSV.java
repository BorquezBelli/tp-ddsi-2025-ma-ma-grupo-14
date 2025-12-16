package dds.ar.utn.estatica.models.entities.lector;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.Ubicacion;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LectorCSV implements ILector {

    public List<String> interpretarLinea(String linea, char delimitador, char subdivision){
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

    public List<Hecho> leerHechos(MultipartFile archivo) {
        List<Hecho> hechosAretornar = new ArrayList<>();
        try (Scanner scanner = new Scanner(archivo.getInputStream())) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String lineaCSV = scanner.nextLine();
                List<String> hechosCSV = this.interpretarLinea(lineaCSV,',','\"');
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                Hecho hechoAgregado = Hecho.builder()
                        .titulo(hechosCSV.get(0))
                        .descripcion(hechosCSV.get(1))
                        .categoria(hechosCSV.get(2))
                        .ubicacion(new Ubicacion(Double.parseDouble(hechosCSV.get(3)),Double.parseDouble(hechosCSV.get(4))))
                        .fechaAcontecimiento(LocalDate.parse(hechosCSV.get(5),formatoFecha))
                        .fechaReporte(LocalDateTime.now())
                        .build();
                hechosAretornar.add(hechoAgregado);
            }
        } catch (IOException e) { throw new RuntimeException(e); }
        return hechosAretornar;
    }
}