package com.retail.auth.utility;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;

@Component
public class JWTUtils {

    private final String SECRET_KEY = "Hk8zLxVfA9sN2eBvTq4YjKp1WrCmZt7X";
    private final SecretKey secretKey;

    public JWTUtils() {
        this.secretKey = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(UserDetails user) {
        return Jwts.builder()
            .setSubject(user.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))  // 1 hour
            .signWith(secretKey, SignatureAlgorithm.HS256)
            .compact();
    }

    public String extractUserName(String token) {
    	System.err.println("inside extractUserName" + token);
        return Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }

    public boolean validateToken(String userName, UserDetails user,String token) {
        //String userName = extractUserName(token);
        return userName.equals(user.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return parseJWTToken(token).getExpiration().before(new Date());
    }

    private Claims parseJWTToken(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
            .getBody();
    }
}
