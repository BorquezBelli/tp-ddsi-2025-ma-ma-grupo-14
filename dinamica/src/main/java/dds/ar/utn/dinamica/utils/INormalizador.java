package dds.ar.utn.dinamica.utils;

import java.time.LocalDateTime;

public interface INormalizador {
    String normalizar(String texto);
    LocalDateTime normalizarFecha(String fechaStr);
}
