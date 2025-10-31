package ar.utn.ba.vistas.services;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class GeoRefService {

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

    // ===== 1) Todas las provincias (con centroide) =====
    public List<Provincia> provincias() {
        Map<String, Object> resp = client.get()
                .uri(uri -> uri.path("/provincias")
                        .queryParam("campos", "id,nombre,centroide")
                        .queryParam("max", 100) // suficiente para 23 provincias
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> arr = (List<Map<String, Object>>) resp.get("provincias");
        return arr.stream().map(p -> new Provincia(
                (String) p.get("id"),
                (String) p.get("nombre"),
                toPunto((Map<String, Object>) p.get("centroide"))
        )).toList();
    }

    // ===== 2) Todos los municipios de una provincia =====
    // provincia: nombre o id (p.ej. "buenos aires" o "06")
    public List<Municipio> municipiosDeProvincia(String provincia) {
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
        )).toList();
    }

    // ===== 3) Todas las localidades de un municipio (dentro de una provincia) =====
    // provincia/municipio: nombre o id. Ej: provincia="buenos aires", municipio="la matanza"
    public List<Localidad> localidadesDeMunicipio(String provincia, String municipio) {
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
        )).toList();
    }

    // ===== 4) Punto (lat, lon) por provincia + municipio + localidad =====
    // localidad: nombre oficial de la localidad/ciudad (ej: "san justo")
    public Optional<Punto> punto(String provincia, String municipio, String localidad) {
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

    // ===== NUEVO: helpers para el UI (nombres) =====
    public List<String> nombresProvincias() {
        return provincias().stream()
                .map(Provincia::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    public List<String> nombresMunicipios(String provincia) {
        if (provincia == null || provincia.isBlank()) return List.of();
        return municipiosDeProvincia(provincia).stream()
                .map(Municipio::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    public List<String> nombresLocalidades(String provincia, String municipio) {
        if (provincia == null || provincia.isBlank() || municipio == null || municipio.isBlank()) return List.of();
        return localidadesDeMunicipio(provincia, municipio).stream()
                .map(Localidad::nombre)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    // ===== OPCIONAL: helpers para el UI (value=id, label=nombre) =====
    public List<Option> opcionesProvincias() {
        return provincias().stream()
                .sorted(Comparator.comparing(Provincia::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(p -> new Option(p.id(), p.nombre()))
                .toList();
    }

    public List<Option> opcionesMunicipios(String provincia) {
        if (provincia == null || provincia.isBlank()) return List.of();
        return municipiosDeProvincia(provincia).stream()
                .sorted(Comparator.comparing(Municipio::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(m -> new Option(m.id(), m.nombre()))
                .toList();
    }

    public List<Option> opcionesLocalidades(String provincia, String municipio) {
        if (provincia == null || provincia.isBlank() || municipio == null || municipio.isBlank()) return List.of();
        return localidadesDeMunicipio(provincia, municipio).stream()
                .sorted(Comparator.comparing(Localidad::nombre, String.CASE_INSENSITIVE_ORDER))
                .map(l -> new Option(l.id(), l.nombre()))
                .toList();
    }

    // ===== Helper =====
    private static Punto toPunto(Map<String, Object> c) {
        if (c == null) return new Punto(Double.NaN, Double.NaN);
        return new Punto(
                ((Number) c.get("lat")).doubleValue(),
                ((Number) c.get("lon")).doubleValue()
        );
    }
}
