package ar.utn.ba.usuarios.exceptions;

public class InvalidTokenTypeException extends RuntimeException {
    public InvalidTokenTypeException(String tipo) {
        super("El token no es de tipo " + tipo);
    }
}
