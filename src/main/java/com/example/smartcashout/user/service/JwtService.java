package com.example.smartcashout.user.service;

import com.example.smartcashout.user.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.*;
import java.util.function.Function;


@Service
public class JwtService {

    private final String secretKey;
    private final long jwtExpiration;

    public JwtService(@Value("${security.jwt.secret-key}") String secretKey,
                      @Value("${security.jwt.expiration-time}") long jwtExpiration) {
        this.secretKey = secretKey;
        this.jwtExpiration = jwtExpiration;
    }

    public String extractEmail(String token) {
        System.out.println("Extracting email from token: " + token);
        String email = extractClaim(token, claims -> claims.get("email", String.class));
        System.out.println("Extracted email: " + email);
        return email;
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        System.out.println("Claims in token: " + claims);
        return claimsResolver.apply(claims);
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> extraClaims = new HashMap<>();
        if (userDetails instanceof User) {
            extraClaims.put("email", ((User) userDetails).getEmail());
        }
        String token = buildToken(extraClaims, userDetails, jwtExpiration);
        System.out.println("Generated token: " + token);
        return token;
    }

    private String buildToken(Map<String, Object> extraClaims, UserDetails userDetails, long expiration) {
        String token = Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(((User) userDetails).getEmail())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
        System.out.println("Built token: " + token);
        return token;
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        System.out.println("Validating token: " + token);
        try {
            String email = extractEmail(token);
            User user = (User) userDetails;
            boolean valid = email != null && email.equals(user.getEmail()) && !isTokenExpired(token);
            System.out.println("Token valid: " + valid);
            return valid;
        } catch (Exception e) {
            System.out.println("Token validation error: " + e.getMessage());
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        Date expiration = extractExpiration(token);
        System.out.println("Token expiration: " + expiration + ", current time: " + new Date());
        return expiration.before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(getSignInKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            System.out.println("Extracted claims: " + claims);
            return claims;
        } catch (Exception e) {
            System.out.println("Failed to parse JWT: " + e.getMessage());
            throw e;
        }
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
