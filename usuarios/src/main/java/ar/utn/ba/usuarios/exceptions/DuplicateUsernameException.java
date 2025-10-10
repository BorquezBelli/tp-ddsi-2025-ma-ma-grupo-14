package ar.utn.ba.usuarios.exceptions;

public class DuplicateUsernameException extends RuntimeException {
    public DuplicateUsernameException(String username) {
        super("El usuario " + username + " ya existe");
    }
}
