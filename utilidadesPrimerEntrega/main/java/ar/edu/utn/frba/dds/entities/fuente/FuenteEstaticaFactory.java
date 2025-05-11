package ar.edu.utn.frba.dds.entities.fuente;

import ar.edu.utn.frba.dds.entities.fuente.estrategiasDeObtencionDeHechos.EstrategiaDeObtencionDeHechosPorCSV;

public class FuenteEstaticaFactory {

        public static FuenteEstatica crearFuenteEstaticaPorCSV(String nombre, String path){
            return new FuenteEstatica(nombre,crearEstrategiaDeObtencionDeHechosPorCSV(path));
        }

        public static void cambiarEstrategiaDeObtencionALecturaDeCSV(FuenteEstatica fuenteEstatica, String path){
            fuenteEstatica.setEstrategiaDeObtencionDeHechos(crearEstrategiaDeObtencionDeHechosPorCSV(path));
        }

        public static EstrategiaDeObtencionDeHechosPorCSV crearEstrategiaDeObtencionDeHechosPorCSV(String path){
            return new EstrategiaDeObtencionDeHechosPorCSV(path);
        }
}
