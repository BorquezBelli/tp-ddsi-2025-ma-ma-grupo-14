package ar.edu.utn.frba.dds.entities.hecho.solicitudDeEliminacion;

// Definición de la excepción personalizada
public class JustificacionInvalidaException extends RuntimeException {

    // Constructor con mensaje
    public JustificacionInvalidaException(String mensaje) {
        super(mensaje);
    }

}