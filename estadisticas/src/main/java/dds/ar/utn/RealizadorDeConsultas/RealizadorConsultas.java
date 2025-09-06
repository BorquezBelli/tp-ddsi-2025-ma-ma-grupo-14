package dds.ar.utn.RealizadorDeConsultas;

import dds.ar.utn.RealizadorDeConsultas.Preguntas.IPregunta;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RealizadorConsultas implements IRealizadorDeConsultas {
    private final List<IPregunta> preguntas;


    public RealizadorConsultas(List<IPregunta> preguntas){
        this.preguntas = preguntas;
    }

    @Override
    public void realizarPreguntas() {
        preguntas.parallelStream().forEach(IPregunta::realizarPregunta);
    }
}
