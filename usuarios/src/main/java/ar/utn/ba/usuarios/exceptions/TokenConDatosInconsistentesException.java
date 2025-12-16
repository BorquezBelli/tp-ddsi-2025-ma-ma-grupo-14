package ar.utn.ba.usuarios.exceptions;

public class TokenConDatosInconsistentesException extends RuntimeException {
    public TokenConDatosInconsistentesException(String message) {
        super(message);
    }
}
