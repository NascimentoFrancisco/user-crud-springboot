package com.study.user.modules.services.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtService {

    @Value("${spring.security.jwt-secret-key}")
    public String secret_key;

    public String generateToken(String email){
        Map<String, Object> claims = new HashMap<>();
        return this.createToken(claims, email);
    }

    private String createToken(Map<String, Object> claims, String email) {
        return Jwts.builder()
                .claims().add(claims)
                .and()
                .subject(email)
                .issuedAt(this.getCurrentTime())
                .expiration(this.generateExprirationDate())
                .signWith(this.getSignKey())
                .compact();
    }

    private Date generateExprirationDate(){
        return Date.from(
            ZonedDateTime.now(ZoneId.of("America/Sao_Paulo"))
                .plusHours(1)
                .toInstant()
        );
    }

    private Date getCurrentTime(){
        return Date.from(
                ZonedDateTime.now(ZoneId.of("America/Sao_Paulo"))
                        .toInstant()
        );
    }

    private SecretKey getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(this.secret_key);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = this.extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(this.getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Date extractExpiration(String token){
        return this.extractClaim(token, claims -> claims.getExpiration());
    }

    public String extractUsername(String token){
        return this.extractClaim(token, claims -> claims.getSubject());
    }

    public Boolean isTokenExpired(String token){
        return this.extractExpiration(token).before(this.getCurrentTime());
    }

    public Boolean validateToken(String token, UserDetails userDetails){
        final String username = this.extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

}
