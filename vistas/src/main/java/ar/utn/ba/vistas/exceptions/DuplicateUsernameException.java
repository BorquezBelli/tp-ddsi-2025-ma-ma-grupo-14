package ar.utn.ba.vistas.exceptions;

public class DuplicateUsernameException extends RuntimeException {
    public DuplicateUsernameException(String username) {
        super("El usuario" + username + "ya existe" );
    }
}
