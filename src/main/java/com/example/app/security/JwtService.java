package com.example.app.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtService {
  private final SecretKey key;
  private final long expiry;

  public JwtService(@Value("${app.jwt.secret}") String secret,
                    @Value("${app.jwt.expiration-ms}") long expiry) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expiry = expiry;
  }

  public String generate(String subject, Map<String,Object> claims) {
    long now = System.currentTimeMillis();
    return Jwts.builder()
      .setSubject(subject)
      .addClaims(claims)
      .setIssuedAt(new Date(now))
      .setExpiration(new Date(now + expiry))
      .signWith(key, SignatureAlgorithm.HS256)
      .compact();
  }

  public String subject(String token) {
    return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
  }
}
