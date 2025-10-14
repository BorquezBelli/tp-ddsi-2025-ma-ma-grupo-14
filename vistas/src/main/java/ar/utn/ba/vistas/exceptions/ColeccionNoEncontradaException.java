package ar.utn.ba.vistas.exceptions;

public class ColeccionNoEncontradaException extends RuntimeException {
    public ColeccionNoEncontradaException() {
        super("No se encontro la coleccion solicitada" );
    }
}