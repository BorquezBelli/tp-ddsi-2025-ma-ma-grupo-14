package dds.ar.utn.utils;

import java.time.LocalDateTime;

public interface INormalizador {
    public String normalizar(String texto);
    LocalDateTime normalizarFecha(String fechaStr);
}
