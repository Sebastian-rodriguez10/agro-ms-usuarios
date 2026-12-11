
package com.agronet.agro_ms_usuarios.auth.jwt;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.agronet.agro_ms_usuarios.auth.entity.Usuarios;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${security.jwt.secret-key}")
    private String secretKey;

    /**
     * Expiracion del token en milisegundos
     */
    @Value("${security.jwt.token-expiration}")
    private Long tokenExpiration;

    /**
     * Transforma la clave secreta a un objeto SecretKey
     */
    private SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Genera un token JWT para el usuario
     */
    public String generateToken(Usuarios usuario) {

        Date fechaActual = new Date();

        Date fechaExpiracion = new Date(
            fechaActual.getTime() + tokenExpiration
        );

        return Jwts.builder()
                .subject(usuario.getCorreo())
                .claim("id", usuario.getId())
                .claim("rol", usuario.getRol().name())
                .issuedAt(fechaActual)
                .expiration(fechaExpiracion)
                .signWith(getSignKey())
                .compact();
    }
}
