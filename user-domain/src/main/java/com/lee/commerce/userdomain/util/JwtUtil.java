package com.lee.commerce.userdomain.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class JwtUtil {

  private final SecretKey secretKey;
  private final Long jwtExpiration;

  public JwtUtil(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration}") Long expiration) {
    this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.jwtExpiration = expiration;
  }

  public String generateToken(Long id) {
    Date now = new Date();
    Date expiryDate = new Date(now.getTime() + jwtExpiration);
    return Jwts.builder()
        .subject(id.toString())
        .issuedAt(now)
        .expiration(expiryDate)
        .signWith(secretKey)
        .compact();
  }

  public boolean validateToken(String token) {
    try {
      Jwts.parser()
          .verifyWith(secretKey)
          .build()
          .parseSignedClaims(token);
      return true;
    } catch (Exception e) {
      return false;
    }
  }

  public Long getUserIdFromJwtToken(String token) {
    try {
      String subject = Jwts.parser()
          .verifyWith(secretKey)
          .build()
          .parseSignedClaims(token)
          .getPayload()
          .getSubject();
      return Long.parseLong(subject);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("토큰에 유효하지 않은 사용자 ID가 포함되어 있습니다", e);
    }
  }

}
