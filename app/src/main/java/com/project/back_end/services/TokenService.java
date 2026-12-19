package com.project.back_end.services;
import com.project.back_end.models.*;
import com.project.back_end.repo.*;
import com.project.back_end.DTO.*;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import java.time.*;
import java.util.*;
@org.springframework.stereotype.Component
public class TokenService {
    @Value("${jwt.secret}") private String secret;
    @Autowired private AdminRepository admins;
    @Autowired private DoctorRepository doctors;
    @Autowired private PatientRepository patients;
    private javax.crypto.SecretKey getSigningKey() {
        return io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
    public String generateToken(String email, String role) {
        return io.jsonwebtoken.Jwts.builder().subject(email).claim("role", role)
            .issuedAt(new Date()).expiration(Date.from(java.time.Instant.now().plusSeconds(3600)))
            .signWith(getSigningKey()).compact();
    }
    private io.jsonwebtoken.Claims claims(String token) {
        return io.jsonwebtoken.Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
    }
    public String extractEmail(String token) { return claims(token).getSubject(); }
    public boolean validateToken(String token, String user) {
        try {
            var c = claims(token);
            if (!user.equals(c.get("role", String.class))) return false;
            String email = c.getSubject();
            return switch (user) {
                case "admin" -> admins.findByUsername(email) != null;
                case "doctor" -> doctors.findByEmail(email) != null;
                case "patient" -> patients.findByEmail(email) != null;
                default -> false;
            };
        } catch (Exception e) { return false; }
    }
}
