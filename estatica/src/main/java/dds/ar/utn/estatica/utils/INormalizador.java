package dds.ar.utn.estatica.utils;

import java.time.LocalDateTime;

public interface INormalizador {
    String normalizar(String texto);
    LocalDateTime normalizarFecha(String fechaStr);
}
