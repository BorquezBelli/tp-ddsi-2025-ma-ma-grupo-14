package dds.ar.utn.estatica.utils;

import dds.ar.utn.estatica.models.entities.Rol;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class JwtUtil {

    private static final String SECRET_KEY = "3f2f4a3b0b9c1e8a7d6c5b4a3a2f1c9e0d7f6a5b4c3d2e1f0a9b8c7d6e5f4a3"; // Cambia esto por una clave segura
    @Getter
    private static final SecretKey key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(SECRET_KEY));

    private static final long ACCESS_TOKEN_VALIDITY = 15 * 60 * 1000; // 15 min
    private static final long REFRESH_TOKEN_VALIDITY = 7 * 24 * 60 * 60 * 1000; // 7 días

    public static String generarAccessToken(String username, List<Rol> roles, Long userId) {

        List<String> nombresDeRoles = roles.stream()
                .map(Rol::name)
                .toList();

        return Jwts.builder()
                .setSubject(username)
                .setIssuer("usuarios")
                .setExpiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_VALIDITY))
                .claim("roles", nombresDeRoles)
                .claim("userId", userId)
                .signWith(key)
                .compact();
    }

    public static String generarRefreshToken(String username, List<Rol> roles, Long userId) {

        List<String> nombresDeRoles = roles.stream()
                .map(Rol::name)
                .toList();

        return Jwts.builder()
                .setSubject(username)
                .setIssuer("usuarios")
                .setExpiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_VALIDITY))
                .claim("type", "refresh") // diferenciamos refresh del access
                .claim("roles", nombresDeRoles)
                .claim("userId", userId)
                .signWith(key)
                .compact();
    }

    public static String validarToken(String token) {// al validar obtenemos el SUBJECT y los CLAIMS, no hace falta una funcion que obtenga los claims a parte
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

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

    public static Boolean validarTipo(Claims claims,String tipo) {// obtenemos claims del token
        return tipo.equals(claims.get("type").toString());
    }

    public static Long obtenerUserId(Claims claims){
        // preservar el mismo userId del refresh
        Number uid = claims.get("userId", Number.class);
        return uid != null ? uid.longValue() : null;
    }

}