package ar.edu.utn.frba.dds;

import ar.edu.utn.frba.dds.entities.administrador.Administrador;
import ar.edu.utn.frba.dds.entities.coleccion.CaracteristicaFactory;
import ar.edu.utn.frba.dds.entities.coleccion.Coleccion;
import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion.EstadoDeSolicitud;
import ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion.SolicitudDeEliminacion;
import ar.edu.utn.frba.dds.entities.usuario.Contribuyente;
import ar.edu.utn.frba.dds.entities.usuario.Visualizador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestSolicitudes {
    private Hecho hecho;
    private FuenteEstatica fuenteEstatica;
    private Coleccion coleccion;
    private SolicitudDeEliminacion solicitudDeEliminacion1;
    private SolicitudDeEliminacion solicitudDeEliminacion2;
    private Administrador admin;
    private Contribuyente contribuyente;

    @BeforeEach
    public void setUp(){
        this.fuenteEstatica = new FuenteEstatica("src/test/java/ar/edu/utn/frba/dds/resource/prueba.csv");
        this.coleccion = Coleccion.of("Coleccion prueba", "Esto es una prueba");
        coleccion.setFuente(fuenteEstatica);
        this.admin = new Administrador("Pepito");
        this.contribuyente = new Contribuyente();
    }


    @Test
    @DisplayName("Rechazo y luego acepto solicitud de eliminacion: Probamos que el estado de la solicitud sea RECHAZADA y luego ACEPTADA")
    public void EvaluarSolicitudDeEliminacion(){

        Hecho hecho = coleccion.obtenerHechos(CaracteristicaFactory.crearCaracteristicaTitulo("Brote de enfermedad contagiosa causa estragos en San Lorenzo, Santa Fe")).iterator().next();

        this.solicitudDeEliminacion1 = new SolicitudDeEliminacion(hecho,"Java es un lenguaje de programación poderoso y multiplataforma, creado en 1995. Su lema \"Write Once, Run Anywhere\" lo hace ideal para desarrollo web, móvil y empresarial. Con una sintaxis clara y orientación a objetos, Java es perfecto para principiantes y expertos. Sus frameworks como Spring y herramientas como Maven optimizan el trabajo. La JVM garantiza seguridad y portabilidad. Aprender Java abre puertas en Android, Big Data y cloud computing. Empresas como Netflix, LinkedIn y Uber lo usan. Domina conceptos como herencia, polimorfismo y threads. Practica con proyectos reales: APIs, microservicios o apps Android. La comunidad Java es gigante: foros, cursos y certificaciones oficiales de Oracle te ayudarán. ¡Java es futuro!");
        hecho.agregarSolicitudDeEliminacion(this.solicitudDeEliminacion1);
        admin.evaluarSolicitudDeEliminacion(solicitudDeEliminacion1,false, solicitudDeEliminacion1.getFechaYHoraDeCreacion().plusHours(24));
        System.out.printf("-------------------------------------------------\n");
        contribuyente.navegarColeccion(coleccion);
        System.out.printf("-------------------------------------------------\n");
        Assertions.assertEquals(EstadoDeSolicitud.RECHAZADA, solicitudDeEliminacion1.getEstado());

        this.solicitudDeEliminacion2 = new SolicitudDeEliminacion(hecho,"Java es un lenguaje de programación poderoso y multiplataforma, creado en 1995. Su lema \"Write Once, Run Anywhere\" lo hace ideal para desarrollo web, móvil y empresarial. Con una sintaxis clara y orientación a objetos, Java es perfecto para principiantes y expertos. Sus frameworks como Spring y herramientas como Maven optimizan el trabajo. La JVM garantiza seguridad y portabilidad. Aprender Java abre puertas en Android, Big Data y cloud computing. Empresas como Netflix, LinkedIn y Uber lo usan. Domina conceptos como herencia, polimorfismo y threads. Practica con proyectos reales: APIs, microservicios o apps Android. La comunidad Java es gigante: foros, cursos y certificaciones oficiales de Oracle te ayudarán. ¡Java es futuro!");
        hecho.agregarSolicitudDeEliminacion(this.solicitudDeEliminacion2);
        admin.evaluarSolicitudDeEliminacion(solicitudDeEliminacion2,true, solicitudDeEliminacion2.getFechaYHoraDeCreacion().plusHours(2));
        contribuyente.navegarColeccion(coleccion);
        Assertions.assertEquals(EstadoDeSolicitud.ACEPTADA, solicitudDeEliminacion2.getEstado());
    }

}

