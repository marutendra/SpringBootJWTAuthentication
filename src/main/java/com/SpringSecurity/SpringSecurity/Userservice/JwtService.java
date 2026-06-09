package com.SpringSecurity.SpringSecurity.Userservice;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
@Service
public class JwtService {

    private static final String SECRET= "mySuperSecretKeyForJwtAuthentication123456";

    // this section is for genrating JWT token

    public String genrateToken(String username , String role){
        HashMap<String ,Object> claims = new HashMap<>();
        claims.put("Role",role);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*30))
                .addClaims(claims)
                .signWith(getsignedKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getsignedKey(){
         return Keys.hmacShaKeyFor(SECRET.getBytes()); // it converts Secret key into Secretkey object
    }


    // Verification of token Started from here
    public Claims verifySignatureAndExtractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getsignedKey()) // it tells to the parser that use this key at the time of verification
                .build()
                .parseClaimsJws(token) // it allows to verify the token .. it provide header.payload.signature
                .getBody();  // it make body of payload make it in the form of claims .
    }

    public String extractUsername(String token){
        return verifySignatureAndExtractClaims(token).getSubject();
    }

    public Date expirationTime(String token){
        return verifySignatureAndExtractClaims(token).getExpiration();
    }
    public boolean isTokenExpired(String token){
        return expirationTime(token).before(new Date());
    }



}
