package dds.ar.utn.agregador.models.entities.solicitudes;

// Definición de la excepción personalizada
public class JustificacionInvalidaException extends RuntimeException {

    // Constructor con mensaje
    public JustificacionInvalidaException(String mensaje) {
        super(mensaje);
    }

}