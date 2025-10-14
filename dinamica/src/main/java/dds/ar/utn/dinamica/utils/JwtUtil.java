package dds.ar.utn.dinamica.utils;

import dds.ar.utn.dinamica.models.entities.Rol;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;

import java.security.Key;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JwtUtil {

    @Getter
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // FUNDAMENTAL QUE ESTE REPETIDO EN TODOS LOS SERVICIOS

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

    public static String validarToken(String token) {// al validar obtenemos el SUBJECT y los CLAIMS, no hace falta una funcion que obtenga los claims a parte
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }


    /*
    ESTA ES LA LÓGICA FUNDAMENTAL QUE TIENEN QUE TENER TODOS LOS SERVICIOS PARA LEER TOKENS
    */


}