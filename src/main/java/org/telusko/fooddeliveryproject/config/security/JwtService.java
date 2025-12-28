package org.telusko.fooddeliveryproject.config.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private static final long EXPIRATION_TIME = 15 * 60 * 1000;
    private static final long EXPIRATION_REFRESH_TIME = 24 * 60 * 60 * 1000;

    private static final String SECRET =
            "sgvasfwtacwetvcsgsghscsvtswtvwtvesgxwctvecxwtgvehcvyescevyusecevryeye";

    private static final Key KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    private static final String REFRESH_TOKEN_TYPE = "refresh_token";
    private static final String ACCESS_TOKEN_TYPE = "access_token";

    // ---------------- GENERATE TOKEN ----------------
    public String generateToken(String username, boolean isAccessToken) {

        long expTime = isAccessToken ? EXPIRATION_TIME : EXPIRATION_REFRESH_TIME;
        String tokenType = isAccessToken ? ACCESS_TOKEN_TYPE : REFRESH_TOKEN_TYPE;

        Map<String, Object> claims = new HashMap<>();
        claims.put("typ", tokenType);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expTime))
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // ---------------- GET USERNAME ----------------
    public String getUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // ---------------- VALIDATE TOKEN ----------------
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(KEY)
                    .build()
                    .parseClaimsJws(token);
            return !isTokenExpired(token);
        } catch (JwtException e) {
            return false;
        }
    }

    // ---------------- EXPIRATION CHECK ----------------
    public boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }

    // ---------------- TOKEN TYPE CHECK ----------------
    public boolean isRefreshToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return REFRESH_TOKEN_TYPE.equals(claims.get("typ"));
    }

    public boolean isAccessToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return ACCESS_TOKEN_TYPE.equals(claims.get("typ"));
    }
}
