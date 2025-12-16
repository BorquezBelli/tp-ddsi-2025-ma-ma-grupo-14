package dds.ar.utn.dinamica.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorDeExcepciones {

    @ExceptionHandler(HechoIDInvalidoException.class)
    public ResponseEntity<String> handleHechoIDInvalido(HechoIDInvalidoException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }

    @ExceptionHandler(ContribuyenteException.class)
    public ResponseEntity<String> handleContribuyente(ContribuyenteException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
    }

    @ExceptionHandler(LimiteDiasException.class)
    public ResponseEntity<String> handleLimiteDias(LimiteDiasException exception) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(exception.getMessage());
    }

    @ExceptionHandler(SolicitudIDInvalidaException.class)
    public ResponseEntity<String> handleSolicitudIDInvalida(SolicitudIDInvalidaException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
    }
}
