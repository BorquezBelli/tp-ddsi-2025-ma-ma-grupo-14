package ar.utn.ba.vistas.services;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

@Service
public class GeoRefService {

    // Flag para usar datos hardcodeados debido a caída de la API GeoRef
    private static final boolean HARDCODE = true;

    private final WebClient client = WebClient.builder()
            //.baseUrl("https://apis.datos.gob.ar/georef/api") //Con esta anda todo bien, pero se cae esta version
            .baseUrl("https://apis.datos.gob.ar/georef/api/v2.0") //Version nueva, pero parece que hay endpoints que fallan
            .defaultHeader(HttpHeaders.ACCEPT, "application/json")
            .build();

    // ===== DTOs simples =====
    public record Punto(double lat, double lon) {}
    public record Provincia(String id, String nombre, Punto centroide) {}
    public record Municipio(String id, String nombre, Punto centroide) {}
    public record Localidad(String id, String nombre, Punto centroide) {}

    // Opcional para selects con value/label distintos
    public record Option(String value, String label) {}

    // Coordenadas fijas de Parque Patricios (Comuna 4, CABA)
    private static final Punto PATRICIOS = new Punto(-34.6299, -58.3958);

    // ===== 1) Todas las provincias (con centroide) =====
    public List<Provincia> provincias() {
        if (HARDCODE) {
            return Collections.singletonList(new Provincia("02", "Ciudad Autónoma de Buenos Aires", PATRICIOS));
        }
        Map<String, Object> resp = client.get()
                .uri(uri -> uri.path("/provincias")
                        .queryParam("campos", "id,nombre,centroide")
                        .queryParam("max", 100)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> arr = (List<Map<String, Object>>) resp.get("provincias");
        return arr.stream().map(p -> new Provincia(
                (String) p.get("id"),
                (String) p.get("nombre"),
                toPunto((Map<String, Object>) p.get("centroide"))
        )).collect(Collectors.toList());
    }

    // ===== 2) Todos los municipios de una provincia =====
    // provincia: nombre o id (p.ej. "buenos aires" o "06")
    public List<Municipio> municipiosDeProvincia(String provincia) {
        if (HARDCODE) {
            return Collections.singletonList(new Municipio("CABA-C4", "Comuna 4", PATRICIOS));
        }
        Map<String, Object> resp = client.get()
                .uri(uri -> uri.path("/municipios")
                        .queryParam("provincia", provincia)
                        .queryParam("campos", "id,nombre,centroide")
                        .queryParam("max", 5000)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> arr = (List<Map<String, Object>>) resp.get("municipios");
        return arr.stream().map(m -> new Municipio(
                (String) m.get("id"),
                (String) m.get("nombre"),
                toPunto((Map<String, Object>) m.get("centroide"))
        )).collect(Collectors.toList());
    }

    // ===== 3) Todas las localidades de un municipio (dentro de una provincia) =====
    // provincia/municipio: nombre o id. Ej: provincia="buenos aires", municipio="la matanza"
    public List<Localidad> localidadesDeMunicipio(String provincia, String municipio) {
        if (HARDCODE) {
            return Collections.singletonList(new Localidad("CABA-C4-PP", "Parque Patricios", PATRICIOS));
        }
        Map<String, Object> resp = client.get()
                .uri(uri -> uri.path("/localidades")
                        .queryParam("provincia", provincia)
                        .queryParam("municipio", municipio)
                        .queryParam("campos", "id,nombre,centroide")
                        .queryParam("max", 5000)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> arr = (List<Map<String, Object>>) resp.get("localidades");
        return arr.stream().map(l -> new Localidad(
                (String) l.get("id"),
                (String) l.get("nombre"),
                toPunto((Map<String, Object>) l.get("centroide"))
        )).collect(Collectors.toList());
    }

    // ===== 4) Punto (lat, lon) por provincia + municipio + localidad =====
    // localidad: nombre oficial de la localidad/ciudad (ej: "san justo")
    public Optional<Punto> punto(String provincia, String municipio, String localidad) {
        if (HARDCODE) {
            return Optional.of(PATRICIOS);
        }
        Map<String, Object> resp = client.get()
                .uri(uri -> uri.path("/localidades")
                        .queryParam("provincia", provincia)
                        .queryParam("municipio", municipio)
                        .queryParam("nombre", localidad)
                        .queryParam("max", 1)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> arr = (List<Map<String, Object>>) resp.get("localidades");
        if (arr == null || arr.isEmpty()) return Optional.empty();

        Map<String, Object> centroide = (Map<String, Object>) arr.get(0).get("centroide");
        return Optional.of(toPunto(centroide));
    }

    // ===== Helpers nombres =====
    public List<String> nombresProvincias() {
        if (HARDCODE) return Collections.singletonList("Ciudad Autónoma de Buenos Aires");
        return provincias().stream()
                .map(Provincia::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList());
    }

    public List<String> nombresMunicipios(String provincia) {
        if (HARDCODE) return Collections.singletonList("Comuna 4");
        if (provincia == null || provincia.trim().isEmpty()) return Collections.emptyList();
        return municipiosDeProvincia(provincia).stream()
                .map(Municipio::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList());
    }

    public List<String> nombresLocalidades(String provincia, String municipio) {
        if (HARDCODE) return Collections.singletonList("Parque Patricios");
        if (provincia == null || provincia.trim().isEmpty() || municipio == null || municipio.trim().isEmpty()) return Collections.emptyList();
        return localidadesDeMunicipio(provincia, municipio).stream()
                .map(Localidad::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList());
    }

    // ===== OPCIONAL: helpers para el UI (value=id, label=nombre) =====
    public List<Option> opcionesProvincias() {
        if (HARDCODE) return Collections.singletonList(new Option("02", "Ciudad Autónoma de Buenos Aires"));
        return provincias().stream()
                .sorted(Comparator.comparing(Provincia::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(p -> new Option(p.id(), p.nombre()))
                .collect(Collectors.toList());
    }

    public List<Option> opcionesMunicipios(String provincia) {
        if (HARDCODE) return Collections.singletonList(new Option("CABA-C4", "Comuna 4"));
        if (provincia == null || provincia.trim().isEmpty()) return Collections.emptyList();
        return municipiosDeProvincia(provincia).stream()
                .sorted(Comparator.comparing(Municipio::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(m -> new Option(m.id(), m.nombre()))
                .collect(Collectors.toList());
    }

    public List<Option> opcionesLocalidades(String provincia, String municipio) {
        if (HARDCODE) return Collections.singletonList(new Option("CABA-C4-PP", "Parque Patricios"));
        if (provincia == null || provincia.trim().isEmpty() || municipio == null || municipio.trim().isEmpty()) return Collections.emptyList();
        return localidadesDeMunicipio(provincia, municipio).stream()
                .sorted(Comparator.comparing(Localidad::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(l -> new Option(l.id(), l.nombre()))
                .collect(Collectors.toList());
    }

    // ===== Helper =====
    private static Punto toPunto(Map<String, Object> c) {
        if (c == null) return new Punto(Double.NaN, Double.NaN);
        return new Punto(((Number) c.get("lat")).doubleValue(), ((Number) c.get("lon")).doubleValue());
    }
}
