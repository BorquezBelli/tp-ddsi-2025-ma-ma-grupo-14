package dds.ar.utn.agregador.models.entities.colecciones.consensos;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioAbsoluto;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioMayoriaSimple;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.impl.CriterioMultiplesMenciones;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.utils.INormalizador;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//NO HACE FALTA PERSISTIRLA, ya que si es a nivel service, puedo hacer que se instancie una nueva cada vez que springboot inicia el service
//Como no tengo que generar criterios en tiempos de ejecucion, si o si tendría que cortar el sistema para crear otro
//por eso no me importa los valores hardcodeados
// NO ME INTERESA GUARDAR ENTIDADES STATELESS QUE SON DEL SERVICE YA QUE LAS PUEDE INSTANCIAR EL SERVICE
// EN CAMBIO, SI SON DE LOGICA DE DOMINIO, AHI PUEDEN SER GENERADAS POR USUARIO Y SEAN APUNTADAS POR OTRAS CLASES, POR ESO SI DEBEN PERSISTIRSE
//importante que se cree apenas se cree el service.

public class ProcesoDeConsenso {

    public static void aplicarAlgoritmos(INormalizador normalizador, Hecho hechoAActualizarConsenso, List<Fuente> fuentes, Set<Hecho>hechos) {

        List<ICriterioConsenso> criterios = new ArrayList<>();
        criterios.add(new CriterioMultiplesMenciones());
        criterios.add(new CriterioAbsoluto());
        criterios.add(new CriterioMayoriaSimple());

       // int cantidadDeFuentesQueTienenAlHechoConsensuado = (int) fuentes.stream().filter(f -> f.esConsensuado(hechoAActualizarConsenso)).count();



        Long cantidadDeFuentesQueTienenAlHechoConsensuado = hechos.stream().filter(
                hecho -> {

                    if (normalizador.normalizar(hechoAActualizarConsenso.getTitulo()).equals(normalizador.normalizar("Consecuencias graves tras Alud en Villa Ángela"))
                    && normalizador.normalizar(hecho.getTitulo()).equals(normalizador.normalizar("Consecuencias graves tras Alud en Villa Ángela"))){
                        int numero = 1;
                    }

                    Boolean titulo= normalizador.normalizar(hechoAActualizarConsenso.getTitulo()).equals(normalizador.normalizar(hecho.getTitulo()));

                    Boolean fecha= (hechoAActualizarConsenso.getFechaAcontecimiento().toLocalDate().minusDays(1).isEqual(hecho.getFechaAcontecimiento().toLocalDate())
                    || hechoAActualizarConsenso.getFechaAcontecimiento().toLocalDate().isEqual(hecho.getFechaAcontecimiento().toLocalDate())
                    ||hechoAActualizarConsenso.getFechaAcontecimiento().toLocalDate().plusDays(1).isEqual(hecho.getFechaAcontecimiento().toLocalDate()));

                    Boolean cat=hechoAActualizarConsenso.getCategoria().equals(hecho.getCategoria());

                    Boolean prov= (hechoAActualizarConsenso.getProvincia() == null || hecho.getProvincia() == null || (hechoAActualizarConsenso.getProvincia().equals(hecho.getProvincia())));

                    Boolean mun= (hechoAActualizarConsenso.getMunicipio() == null || hecho.getMunicipio() == null || (hechoAActualizarConsenso.getMunicipio().equals(hecho.getMunicipio())));

                    Boolean ciud= (hechoAActualizarConsenso.getCiudad() == null || hecho.getCiudad() == null || (hechoAActualizarConsenso.getCiudad().equals(hecho.getCiudad())));

                    Boolean respuesta= titulo && fecha && cat && prov && mun && ciud;

                    return respuesta;

                }
        ).map(Hecho::getFuente)
                .distinct()
                .count();

        hechoAActualizarConsenso.vaciarConsensos();

        criterios.forEach( criterio -> {

            criterio.aplicarCriterio(cantidadDeFuentesQueTienenAlHechoConsensuado,(long) fuentes.size(),hechoAActualizarConsenso);
        });
    }
}
