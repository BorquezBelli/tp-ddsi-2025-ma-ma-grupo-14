package ar.edu.utn.frba.dds;

import ar.edu.utn.frba.dds.entities.administrador.Administrador;
import ar.edu.utn.frba.dds.entities.coleccion.CaracteristicaFactory;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.coleccion.CriterioDePertenencia;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstaticaFactory;
import ar.edu.utn.frba.dds.entities.fuente.SistemaDeArchivos;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.hecho.CategoriaFactory;
import ar.edu.utn.frba.dds.entities.usuario.Participante;
import ar.edu.utn.frba.dds.entities.usuario.Visualizador;
import ar.edu.utn.frba.dds.entities.usuario.rol.Rol;
import ar.edu.utn.frba.dds.TestSolicitudes;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

@Getter
@Setter
public class TestColeccion {
    private FuenteEstatica fuente;
    private Coleccion coleccion;
    private CriterioDePertenencia criterioDePertenencia;
    private Visualizador visualizador;
    private LocalDate fechaInicial = LocalDate.of(2000, 1, 1);
    private LocalDate fechaFinal = LocalDate.of(2010, 1, 1);


    @BeforeEach
    public void setUp(){
        //hardcodeado... mockear?

        this.fuente= FuenteEstaticaFactory.crearFuenteEstaticaPorCSV("Una fuente","src/test/java/ar/edu/utn/frba/dds/resource/prueba.csv");
        this.coleccion = Coleccion.of("Coleccion prueba", "Esto es una prueba"); //Prueba 1.1

        coleccion.setFuente(fuente);//Prueba 1.1
        this.visualizador = new Visualizador();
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
    @DisplayName("Se prueba la coleccion devuelva los hechos")
    public void SeCreaLaColeccion(){
        Assertions.assertFalse(coleccion.obtenerHechos().isEmpty());
    }

    @Test
    @DisplayName("1.1 Se prueba que se cree una colección correctamente, esto se verifica intentando obtener los hechos de la colección")
    public void ObtenerHechos(){
        visualizador.navegarColeccion(this.coleccion, null);
    }

    @Test
    @DisplayName("1.2 Se prueba que se aplique correctamente un criterio de pertenencia a la coleccion")
    public void AplicarCriterioDePertenencia(){
        visualizador.navegarColeccion(this.coleccion, null);
        this.criterioDePertenencia = new CriterioDePertenencia();
        coleccion.setCriterioDePertenencia(this.criterioDePertenencia);//   01/01/2000 01/01/2010
        coleccion.agregarCaracteristicaACriterioDePertenencia(CaracteristicaFactory.crearCaracteristicaIntervaloDeTiempo(fechaInicial,fechaFinal));
        System.out.printf("-------------------------------------------------\n");
        visualizador.navegarColeccion(this.coleccion, null);
        coleccion.agregarCaracteristicaACriterioDePertenencia(CaracteristicaFactory.crearCaracteristicaCategoria(CategoriaFactory.getCategoria("Caída de aeronave")));
        System.out.printf("-------------------------------------------------\n");
        visualizador.navegarColeccion(this.coleccion, null);
    }

    @Test
    @DisplayName("1.3 Aplicar filtros del visualizador")
    public void AplicarFiltro(){
        visualizador.navegarColeccion(coleccion, CaracteristicaFactory.crearCaracteristicaCategoria(CategoriaFactory.getCategoria("Caída de aeronave")), CaracteristicaFactory.crearCaracteristicaTitulo("un titulo"));
    }

    @Test
    @DisplayName("1.4 Agregar etiqueta")
    public void AgregarEtiqueta(){
        Etiqueta primerEtiqueta = new Etiqueta ("Olavarría");
        Etiqueta segundaEtiqueta = new Etiqueta ("Grave");
        Hecho unHecho = coleccion.obtenerHechos(CaracteristicaFactory.crearCaracteristicaTitulo("Caída de aeronave impacta en Olavarría")).iterator().next();
        unHecho.agregarEtiqueta(primerEtiqueta);
        unHecho.agregarEtiqueta(segundaEtiqueta);
        boolean contieneEtiquetas = unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta->unaEtiqueta.esLaMismaEtiquetaQue(primerEtiqueta)) &&
                                    unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta->unaEtiqueta.esLaMismaEtiquetaQue(segundaEtiqueta));
        Assertions.assertTrue(contieneEtiquetas);
    }

}



