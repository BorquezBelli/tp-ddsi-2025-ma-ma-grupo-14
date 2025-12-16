package ar.utn.ba.vistas.utils.impl;

import ar.utn.ba.vistas.utils.INormalizador;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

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

        String value = fechaStr.trim();

        try {
            // CASO 1: viene con zona UTC (ej: 2003-09-05T00:00:00.000000Z)
            if (value.endsWith("Z")) {
                return LocalDateTime.ofInstant(
                        Instant.parse(value),
                        ZoneId.systemDefault()
                );
            }

            // CASO 2: formatos locales (con o sin hora)
            return LocalDateTime.parse(value, FLEXIBLE_FORMATTER);

        } catch (DateTimeParseException e) {

            // CASO 3: solo fecha (yyyy-MM-dd)
            try {
                return LocalDate.parse(value).atStartOfDay();
            } catch (Exception ex) {
                throw new IllegalArgumentException("Fecha no válida: " + fechaStr, ex);
            }
        }
    }

    @Override
    public String enriquecerFecha(LocalDateTime fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "d 'de' MMMM, yyyy. h:mm a",
                new Locale("es", "ES")
        );
        return fecha.format(formatter)
                .replace("AM", "a.m.")
                .replace("PM", "p.m.");
    }
}
