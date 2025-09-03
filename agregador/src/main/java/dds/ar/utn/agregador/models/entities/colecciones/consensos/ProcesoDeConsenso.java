package dds.ar.utn.agregador.models.entities.colecciones.consensos;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioAbsoluto;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioMayoriaSimple;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioMultiplesMenciones;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;


import java.util.ArrayList;
import java.util.List;

//NO HACE FALTA PERSISTIRLA, ya que si es a nivel service, puedo hacer que se instancie una nueva cada vez que springboot inicia el service
//Como no tengo que generar criterios en tiempos de ejecucion, si o si tendría que cortar el sistema para crear otro
//por eso no me importa los valores hardcodeados
// NO ME INTERESA GUARDAR ENTIDADES STATELESS QUE SON DEL SERVICE YA QUE LAS PUEDE INSTANCIAR EL SERVICE
// EN CAMBIO, SI SON DE LOGICA DE DOMINIO, AHI PUEDEN SER GENERADAS POR USUARIO Y SEAN APUNTADAS POR OTRAS CLASES, POR ESO SI DEBEN PERSISTIRSE
//importante que se cree apenas se cree el service.

public class ProcesoDeConsenso {

    private final List<ICriterioConsenso> criterios;

    public ProcesoDeConsenso() {
        criterios = new ArrayList<>();
        criterios.add(new CriterioMultiplesMenciones());
        criterios.add(new CriterioAbsoluto());
        criterios.add(new CriterioMayoriaSimple());
    }

    public void aplicarAlgoritmos(Hecho hecho, List<Fuente>fuentes) {

            int cantidadDeFuentesQueTienenAlHechoConsensuado = (int) fuentes.stream().filter(f -> f.esConsensuado(hecho)).count();

            hecho.vaciarConsensos();

            criterios.forEach( criterio -> {criterio.aplicarCriterio(cantidadDeFuentesQueTienenAlHechoConsensuado,fuentes.size(),hecho);});
    }
}
