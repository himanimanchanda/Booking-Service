package com.example.bookingservice.security;
import com.example.bookingservice.config.JWTConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.Key;

@Component
public class JWTUtil {
    private final Key key;
    private final long expiration;

    public JWTUtil(JWTConfig config) {

        this.key = Keys.hmacShaKeyFor(config.getSecret().getBytes());
        this.expiration = config.getExpiration();
    }

    public Claims validateToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }
}


