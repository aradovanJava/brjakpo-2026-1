package hr.algebra.brjakpo._2026.project.example.service;

import hr.algebra.brjakpo._2026.project.example.model.Role;
import hr.algebra.brjakpo._2026.project.example.model.User;
import hr.algebra.brjakpo._2026.project.example.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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

	public String generateAccessToken(String username) {

		  User user = userRepository.findByUsername(username)
		            .orElseThrow();

		String roleNames = user.getRoles().stream().map(Role::getName).collect(Collectors.joining(", "));

		return Jwts.builder().setSubject(username).claim("role", roleNames).setIssuedAt(new Date())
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