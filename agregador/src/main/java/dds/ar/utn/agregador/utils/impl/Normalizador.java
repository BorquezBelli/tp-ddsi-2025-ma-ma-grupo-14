package dds.ar.utn.agregador.utils.impl;

import dds.ar.utn.agregador.utils.INormalizador;
import org.springframework.stereotype.Component;

import java.text.Normalizer;

@Component
public class Normalizador implements INormalizador {
    @Override
    public String normalizar(String texto) {
        if (texto == null)
            return null;
        //quitar mayusculas
        String resultado = texto.toLowerCase();
        //quitar tildes
        resultado = Normalizer.normalize(resultado, Normalizer.Form.NFD);
        //quitar acentos, diéresis, etc.
        resultado = resultado.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        //quitar espacios
        resultado = resultado.replaceAll("\\s+", "-");
        return resultado;
    }
}
