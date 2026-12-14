package hr.algebra.brjakpo._2026.project.example.controller.rest;

import hr.algebra.brjakpo._2026.project.example.dto.LoginRequest;
import hr.algebra.brjakpo._2026.project.example.dto.LoginResponse;
import hr.algebra.brjakpo._2026.project.example.dto.RefreshTokenRequest;
import hr.algebra.brjakpo._2026.project.example.service.AuthService;
import hr.algebra.brjakpo._2026.project.example.service.JwtService;
import hr.algebra.brjakpo._2026.project.example.service.RefreshTokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	private final RefreshTokenService refreshTokenService;
	private final JwtService jwtService;

/*
	@PostMapping("/register")
	public RegisterResponse register(@Valid @RequestBody RegisterRequest request) {
		return authService.register(request);
	}
*/
	@PostMapping("/login")
	public LoginResponse login(@Valid @RequestBody LoginRequest request) {
		return authService.login(request);
	}

	@PostMapping("/refresh")
	public LoginResponse refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
		var refreshToken = refreshTokenService.verifyRefreshToken(request.getRefreshToken());
		String newAccessToken = jwtService.generateAccessToken(refreshToken.getUser().getUsername());

		return new LoginResponse(newAccessToken, request.getRefreshToken());
	}

	@PostMapping("/logout")
	public ResponseEntity<?> logout(@RequestBody RefreshTokenRequest request) {
		refreshTokenService.deleteByToken(request.getRefreshToken());
		return ResponseEntity.ok("Logged out successfully");
	}

}
