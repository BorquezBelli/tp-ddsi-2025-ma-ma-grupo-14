package ar.utn.ba.vistas.utils;

import java.time.LocalDateTime;

public interface INormalizador {
    String normalizar(String texto);
    LocalDateTime normalizarFecha(String fechaStr);
    String enriquecerFecha(LocalDateTime fecha);
}
