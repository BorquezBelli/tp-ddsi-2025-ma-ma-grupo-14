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
    private Criterio criterioDePertenenciaLluvia;
    private Criterio criterioDePertenenciaTornadoYLluvia;
    private CaracteristicaCategoria caracteristicaCategoriaLluvia;
    private CaracteristicaCategoria caracteristicaCategoriaTornado;
    private Categoria categoriaLluviaDeHielo;
    private Categoria categoriaTornado;

    @BeforeEach
    public void setUp(){
        //hardcodeado... mockear?
        this.fuente = new FuenteEstatica("src/main/java/ar/edu/utn/frba/dds/entities/fuente/desastres_naturales_argentina.csv");
        this.criterioDePertenenciaLluvia = new Criterio();
        this.criterioDePertenenciaTornadoYLluvia = new Criterio();
        this.categoriaLluviaDeHielo = new Categoria("Lluvia de hielo");
        this.categoriaTornado = new Categoria("Tornado");
        this.caracteristicaCategoriaLluvia = new CaracteristicaCategoria(categoriaLluviaDeHielo);
        this.caracteristicaCategoriaTornado = new CaracteristicaCategoria(categoriaTornado);
        criterioDePertenenciaLluvia.agregarCaracteristica(caracteristicaCategoriaLluvia);
        criterioDePertenenciaTornadoYLluvia.agregarCaracteristica(caracteristicaCategoriaLluvia,caracteristicaCategoriaTornado);
        this.coleccion = Coleccion.of("Desapariciones vinculadas a crímenes de odio", "descripcion", fuente, criterioDePertenenciaLluvia);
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

    @Test
    @DisplayName("Se prueba que se aplica el Criterio de Pertenencia")
    public void AplicarCriterio(){
        Assertions.assertNotEquals(coleccion.obtenerHechos(), this.cambiarCriterio());
    }

    public Set<Hecho> cambiarCriterio(){
        coleccion.setCriterioDePertenencia(criterioDePertenenciaTornadoYLluvia);
        return coleccion.obtenerHechos();
    }
}
