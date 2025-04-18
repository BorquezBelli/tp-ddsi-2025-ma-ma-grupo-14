package ar.edu.utn.frba.dds;

import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.Criterio;
import ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo.CaracteristicaCategoria;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

@Getter
@Setter
public class TestColeccion {
    private FuenteEstatica fuente;
    private Coleccion coleccion;
    private Criterio criterioDePertenencia;

    @BeforeEach
    public void setUp(){
        //hardcodeado... mockear?
        this.fuente = new FuenteEstatica("src/main/java/ar/edu/utn/frba/dds/entities/fuente/desastres_naturales_argentina.csv");
        this.coleccion = Coleccion.of("Desapariciones vinculadas a crímenes de odio", "descripcion", fuente, null);
        this.criterioDePertenencia = new Criterio();
    }

    @Test
    @DisplayName("Se obtiene el titulo de la coleccion")
    public void ObtenerTitulo(){
        Assertions.assertEquals("Desapariciones vinculadas a crímenes de odio", coleccion.getTitulo());
    }

    @Test
    @DisplayName("Tiene una fuente asociada la coleccion")
    public void FuenteAsociada(){
        Assertions.assertTrue(coleccion.getFuente() != null);
        //Assertions.assertTrue(coleccion.contains(fuente));
    }

    /*Mas tarde sigo sobre esta prueba
    @Test
    @DisplayName("Se prueba la coleccion devuelva los hechos")
    public void SeCreaLaColeccion(){
        Assertions.assertTrue(coleccion.obtenerHechos().isEmpty());
    }

     */

}
