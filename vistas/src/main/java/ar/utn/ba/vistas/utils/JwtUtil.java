package ar.utn.ba.vistas.utils;

import ar.utn.ba.vistas.dto.auth.Rol;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
import lombok.Getter;

import javax.crypto.SecretKey;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

public class JwtUtil {

    private static final String SECRET_KEY = "3f2f4a3b0b9c1e8a7d6c5b4a3a2f1c9e0d7f6a5b4c3d2e1f0a9b8c7d6e5f4a3"; // Cambia esto por una clave segura
    @Getter
    private static final SecretKey key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(SECRET_KEY)); // FUNDAMENTAL QUE ESTE REPETIDO EN TODOS LOS SERVICIOS

    public static Claims obtenerClaims(String token) {// obtenemos claims del token
        return Jwts.parserBuilder()
                .setSigningKey(JwtUtil.getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public static List<Rol> obtenerRoles(Claims claims) {// obtenemos claims del token
        List<String> roleNames = (List<String>) claims.get("roles");
        return roleNames != null ? roleNames.stream().map(Rol::valueOf).collect(Collectors.toList()) : new ArrayList<>();
    }


    /*
    ESTA ES LA LÓGICA FUNDAMENTAL QUE TIENEN QUE TENER TODOS LOS SERVICIOS PARA LEER TOKENS
    */


}