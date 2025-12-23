package com.urlShortnerBackEnd.security;


/* This class will contain methods to generate and validate JWT tokens
 and to extract user details from the token.
*/

// Extract the jwt token from the Authorization header of the request
// Validate the token
// Extract user details from the token

// After Successful authetication we will generate the JWT token and send it to the client
// Client will send the token in the Authorization header of the request
// We will validate the token and extract user details from the token
// We will use the user details to authorize the user to access the requested resource
// We will use the token to identify the user in subsequent requests

import com.urlShortnerBackEnd.service.UserDetailsImpl;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.stream.Collectors;
@Component
public class JwtUtils {

    // Tokens Are Sent Using Http Headers (Authorization Header)
    // Format: Authorization: Bearer <token>

    // We will get the jwt Token  From the Header By Removing the Bearer and Space
    // We Will Only get the Jwt Token

    @Value("${jwt.secret}")
    private String jwtSecret;
    @Value("${jwt.expiration}")
    private String jwtExpirationMs;

    public String getJwtFromHeader(HttpServletRequest request){
        String bearerToken = request.getHeader("Authorization");
        if(bearerToken != null && bearerToken.startsWith("Bearer ")){
            return bearerToken.substring(7);
        }
        return null;
    }
    // Now We Need a Method to Generate a Token


   public String generateToken(UserDetailsImpl userDetails) {
        String username = userDetails.getUsername();
        String roles = userDetails.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .collect(Collectors.joining(","));
        long expirationMs = Long.parseLong(jwtExpirationMs);
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMs);
        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(key())
                .compact();
    }
    // we need to get Payload first and then get the subject from the payload which contains the username
    public String getUserNameFromJwtToken(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build().parseSignedClaims(token)
                .getPayload().getSubject();
    }
    public boolean validateToken(String authToken){
        try {
            Jwts.parser().verifyWith((SecretKey) key())
                    .build()
                    .parseSignedClaims(authToken);
            return true; // if it returns true it means that the token is Valid
        } catch (JwtException e) {
            throw new RuntimeException(e);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }
}
