package com.cursosyt.demo.spring_security_course.service.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.io.Decoders;
import java.util.*;



import javax.crypto.SecretKey;



@Service
public class JwtService {

  
   @Value("${security.jwt.expiration-minutes}")
   private Long EXPIRATION_IN_MINUTES;
   
   @Value("${security.jwt.secret-key}")
   private String SECRET_KEY;



     public String generateToken(UserDetails user, Map<String, Object> extraClaims) {

      Date isssuedAt = new Date(System.currentTimeMillis());
      Date expiration = new Date(isssuedAt.getTime() + EXPIRATION_IN_MINUTES * 60 * 1000);

      String jwt = Jwts.builder()

                     .header()
                     .type("JWT")
                     .and()
                     .subject(user.getUsername())
                     .issuedAt(expiration)
                     .expiration(expiration)
                     .claims(extraClaims)                     
                     .signWith(generateKey(),Jwts.SIG.HS256)                     
                     .compact();

      
        return jwt;
     }



     private SecretKey generateKey() {


      byte[] passwordDecoded = Decoders.BASE64.decode(SECRET_KEY);
      return Keys.hmacShaKeyFor(passwordDecoded);
     }

     public String extractUserName(String jwt) {
        
      
      return extractAllClaims(jwt).getSubject();
     }


     private Claims extractAllClaims(String jwt) {
      return Jwts.parser()
      .verifyWith(generateKey())
      .build()
      .parseSignedClaims(jwt)
      .getPayload();

      // return Jwts.parser()
      //    .setSigningKey(generateKey())
      //    .build()
      //    .parseClaimsJws(jwt).getBody();

         
     }
}
