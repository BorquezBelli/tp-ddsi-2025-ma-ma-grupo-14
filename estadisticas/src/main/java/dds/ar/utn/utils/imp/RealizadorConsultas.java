package dds.ar.utn.utils.imp;

import dds.ar.utn.utils.imp.Preguntas.IPregunta;
import dds.ar.utn.utils.IRealizadorDeConsultas;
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
