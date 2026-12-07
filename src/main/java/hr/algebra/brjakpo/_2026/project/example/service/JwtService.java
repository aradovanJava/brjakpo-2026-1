package hr.algebra.brjakpo._2026.project.example.service;

import hr.algebra.brjakpo._2026.project.example.model.User;
import hr.algebra.brjakpo._2026.project.example.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {

	private final UserRepository userRepository;
	
	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.access.expiration}")
	private long accessTokenExpiration;

	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(secret.getBytes());
	}

	public String generateAccessToken(String email) {

		  User user = userRepository.findByEmail(email)
		            .orElseThrow();
		
		return Jwts.builder().setSubject(email).claim("role", user.getRole().name()).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256).compact();  // compact -> convert to string
	}
	
	public String extractUsername(String token) {
	    return Jwts.parser()
                .verifyWith(getSigningKey())
                .build().parseSignedClaims(token)
	            .getPayload()
	            .getSubject();
	}

	public boolean isTokenValid(String token) {
	    try {
	        Jwts.parser()
	                .verifyWith(getSigningKey())
	                .build()
	                .parseSignedClaims(token);
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public Claims extractAllClaims(String token) {
	    return Jwts.parser()
                .verifyWith(getSigningKey())
                .build().parseSignedClaims(token).getPayload();
	}

}