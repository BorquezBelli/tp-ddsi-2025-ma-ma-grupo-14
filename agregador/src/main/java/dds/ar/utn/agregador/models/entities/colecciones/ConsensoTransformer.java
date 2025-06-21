package dds.ar.utn.agregador.models.entities.colecciones;

public class ConsensoTransformer {
    public static Consenso transformar(String consenso){
        if(consenso.equals("Multiples Menciones")){
            return Consenso.MULTIPLESMENCIONES;
        }else if(consenso.equals("Mayoria Simple")){
            return Consenso.MAYORIASIMPLE;
        }else{
            return Consenso.ABSOLUTA;
        }
    }
}
