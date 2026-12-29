//package com.example.LibraryManagementSystem.Service;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.KeyGenerator;
//import javax.crypto.SecretKey;
//import java.security.Key;
//import java.security.NoSuchAlgorithmException;
//import java.time.Instant;
//import java.util.Base64;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//public class jwtService {
//    private String SecretKey = " ";
//
//    public jwtService() {
//        try {
//            KeyGenerator keygen = KeyGenerator.getInstance("HmacSHA256");
//            SecretKey sk = keygen.generateKey();
//            SecretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
//        } catch (NoSuchAlgorithmException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public String generateToken(String username) {
////        Instant now = Instant.now();
//        Map<String,Object> claims = new HashMap<>();
//        return Jwts.builder()
//                .claims()
//                .add(claims)
//
//                .subject(username)
//                .issuedAt(new Date(System.currentTimeMillis()))
//                .expiration(new Date(System.currentTimeMillis()+30*60*1000L))
//                .and()
//                .signWith(getKey())
//                .compact()
//                ;
//    }
//    private Key getKey(){
//        byte[] keyBytes = Decoders.BASE64.decode(SecretKey);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//}
//package com.example.LibraryManagementSystem.Service;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.time.Instant;
//import java.util.Date;
//
//@Service
//public class jwtService {
//
//    private final SecretKey key;
//
//    public jwtService(@Value("${jwt.secret}") String secret) {
//        this.key = Keys.hmacShaKeyFor(
//                Decoders.BASE64.decode(secret)
//        );
//    }
//
//    public String generateToken(String username) {
//
//        Instant now = Instant.now();
//
//        return Jwts.builder()
//                .subject(username)
//                .issuedAt(Date.from(now))
//                .expiration(Date.from(now.plusSeconds(1800)))
//                .signWith(key, Jwts.SIG.HS256)
//                .compact();
//    }
//
//    private Claims getClaims(String token) {
//        return Jwts.parser()
//                .verifyWith(key)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    public String extractUsername(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    public boolean validateToken(String token, UserDetails userDetails) {
//        final String userName = extractUsername(token);
//        return (userName.equals(userDetails.getUsername()) && !isTokenexpired(token));
////        try {
////            Claims claims = getClaims(token);
////
////            return username != null
////                    && username.equals(claims.getSubject())
////                    && claims.getExpiration() != null
////                    && claims.getExpiration().after(new Date());
////
////        } catch (JwtException | IllegalArgumentException e) {
////            return false;
////        }
//
//    }
//    private boolean isTokenexpired(String token){
//        return extractexpiration(token).before(new Date());
//    }
//    private Date extractexpiration(String token){
//        return extract
//    }
//}

package com.example.LibraryManagementSystem.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

@Service
public class jwtService {

    private final SecretKey key;

    public jwtService(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    public String generateToken(String username) {

        Instant now = Instant.now();

        return Jwts.builder()
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(1800)))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    private Claims getClaims(String token) {

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {

        return getClaims(token).getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails) {

        try {
            String username = extractUsername(token);

            return username.equals(userDetails.getUsername())
                    && !isTokenExpired(token);

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {

        return getClaims(token).getExpiration();
    }
}

