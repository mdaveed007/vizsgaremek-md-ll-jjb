//package com.primenready.spring.service;
//
//import com.primenready.spring.model.User;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import lombok.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.util.Date;
//
//@Service
//public class JwtService {
//
//    private final SecretKey key;
//    private final long expirationMs;
//
////    public JwtService(@Value("${application.security.jwt.secret-key}") String secretKey,
////                      @Value("${application.security.jwt.expiration}") long expirationMs) {
////        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
////        this.expirationMs = expirationMs;
////    }
//
//    public String generateToken(User user) {
//        Date now = new Date();
//        return Jwts.builder()
//                .subject(String.valueOf(user.getId()))
//                .claim("role", user.getRole().name())
//                .issuedAt(now)
//                .expiration(new Date(now.getTime() + expirationMs))
//                .signWith(key)
//                .compact();
//    }
//
//    public Integer extractUserId(String token) {
//        return Integer.valueOf(parseClaims(token).getSubject());
//    }
//
//    private Claims parseClaims(String token) {
//        return Jwts.parser()
//                .verifyWith(key)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//}
