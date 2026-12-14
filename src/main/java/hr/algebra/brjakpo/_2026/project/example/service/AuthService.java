package hr.algebra.brjakpo._2026.project.example.service;

import hr.algebra.brjakpo._2026.project.example.dto.LoginRequest;
import hr.algebra.brjakpo._2026.project.example.dto.LoginResponse;
import hr.algebra.brjakpo._2026.project.example.model.User;
import hr.algebra.brjakpo._2026.project.example.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final RefreshTokenService refreshTokenService;

	/*
	public RegisterResponse register(RegisterRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already registered");
		}
		
		User user = User.builder()
		        .email(request.getEmail())
		        .password(passwordEncoder.encode(request.getPassword()))
		        .role(Role.ROLE_USER)
		        .build();

		userRepository.save(user);

		return new RegisterResponse("User registered successfully");
	}

	 */

	public LoginResponse login(LoginRequest request) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		String accessToken = jwtService.generateAccessToken(request.getUsername());
		String refreshToken = refreshTokenService.createRefreshToken(request.getUsername()).getToken();

		return new LoginResponse(accessToken, refreshToken);
	}

}