package dds.ar.utn.agregador.models.exceptions;

public class ColeccionNoExisteException extends RuntimeException {
    public ColeccionNoExisteException(String message) {
        super(message);
    }
}