package dds.ar.utn.agregador.models.exceptions;

// Definición de la excepción personalizada
public class JustificacionInvalidaException extends RuntimeException {

    // Constructor con mensaje
    public JustificacionInvalidaException(String mensaje) {
        super(mensaje);
    }

}