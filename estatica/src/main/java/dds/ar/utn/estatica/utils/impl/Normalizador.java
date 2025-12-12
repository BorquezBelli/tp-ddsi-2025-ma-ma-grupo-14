package dds.ar.utn.estatica.utils.impl;


import dds.ar.utn.estatica.utils.INormalizador;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

@Component
public class Normalizador implements INormalizador {
    @Override
    public String normalizar(String texto) {
        if (texto == null)
            return null;
        //quitar mayusculas
        String resultado = texto.toLowerCase();
        //quitar tildes
        resultado = Normalizer.normalize(resultado, Normalizer.Form.NFD);
        //quitar acentos, diéresis, etc.
        resultado = resultado.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        //quitar espacios
        resultado = resultado.replaceAll("\\s+", "-");
        return resultado;
    }


    private static final DateTimeFormatter FLEXIBLE_FORMATTER = new DateTimeFormatterBuilder()
            .appendOptional(DateTimeFormatter.ISO_LOCAL_DATE_TIME)     // 2025-02-09T21:10:02
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd")) // 2025-02-09
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"))
            .appendOptional(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            .appendOptional(DateTimeFormatter.ISO_INSTANT) // <<< AGREGADO
            .toFormatter()
            .withResolverStyle(ResolverStyle.STRICT);

    @Override
    public LocalDateTime normalizarFecha(String fechaStr) {
        if (fechaStr == null || fechaStr.isBlank()) {
            return LocalDateTime.now();
        }

        try {
            LocalDateTime parsed = LocalDateTime.parse(fechaStr.trim(), FLEXIBLE_FORMATTER);

            // Si solo vino la fecha (sin hora), completamos con 00:00:00
            if (parsed.getHour() == 0 && parsed.getMinute() == 0 && parsed.getSecond() == 0) {
                return parsed; // ya está bien
            }
            return parsed;

        } catch (DateTimeParseException e) {
            // Fallback final: si es solo fecha, forzamos 00:00:00
            try {
                return LocalDate.parse(fechaStr.trim()).atStartOfDay();
            } catch (Exception ex) {
                throw new IllegalArgumentException("Fecha no válida: " + fechaStr, ex);
            }
        }
    }
}
