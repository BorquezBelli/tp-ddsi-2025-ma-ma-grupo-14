package ar.utn.ba.usuarios.exceptions;

public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String operacion) {
        super("Credenciales inválidas para " + operacion);
    }
}
