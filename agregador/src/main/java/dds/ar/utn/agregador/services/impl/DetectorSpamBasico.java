package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.services.IDetectorDeSpam;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class DetectorSpamBasico implements IDetectorDeSpam {
    private final Set<String> PALABRAS_RELLENO = new HashSet<>(Arrays.asList(
            "a", "de", "la", "al", "el", "los", "las", "un", "una", "y",
            "o", "en", "con", "para", "por", "que", "es", "se", "del"
    ));//lista de palabras de relleno (estas palabras no cuentan a la hora de evaluar el puntaje)

    private final Set<String> PALABRAS_TIPICAS_SPAM = new HashSet<>(Arrays.asList(
            "gratis", "descuento", "promocion", "oferta", "ganar", "dinero", "exclusivo", "casino", "loteria"));//lista de típicas palabras spam

    @Override
    public boolean esSpam(String texto){
        //PROCESAR TEXTO
        String textoProcesado = procesar(texto);

        //CONTAR PALABRAS TOTALES
        String[] palabras = textoProcesado.split("\\s+");
        int cantidadDePalabras = palabras.length;

        if (cantidadDePalabras == 0)//si no hay palabras no es spam duh (aunque no calificaria como solicitud pero bueno no evaluo eso aca)
            return false;

        //CONTAR CANTIDAD DE PALABRAS TÍPICAS DE SPAM QUE HAY EN EL TEXTO
        int contador = 0;
        for (String palabra : palabras) {
            if(PALABRAS_TIPICAS_SPAM.contains(palabra)){
                contador++;
            }
        }

        //CALCULO PUNTAJE DE SPAM
        double puntaje = (double)contador/cantidadDePalabras;

        //RESPONDO
        double limite = 0.2;//supongamos que el limite para ser considerado spam es 20% (un 20% de todas las palabras en el texto son típicas de spam)
        return puntaje >= limite;
    }

    public String procesar(String texto){
        //PASAR A MINUSCULAS
        texto = texto.toLowerCase();

        //ELIMINAR CARACTERES ESPECIALES Y NORMALIZAR ESPACOIS
        texto = texto.replaceAll("[^a-záéíóúñ\\s]", " ").trim();
        texto = texto.replaceAll("\\s+", " ");

        //DIVIDIR EN PALABRAS
        String[] palabras = texto.split("\\s+");

        //FILTRAR PALABRAS DE RELLENO
        StringBuilder textoFiltrado = new StringBuilder();
        for(String palabra : palabras){
            if(!PALABRAS_RELLENO.contains(palabra)){
                textoFiltrado.append(palabra).append(" ");
            }
        }
        return textoFiltrado.toString().trim();
    }
}


