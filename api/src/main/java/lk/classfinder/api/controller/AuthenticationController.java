package lk.classfinder.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lk.classfinder.api.dto.JwtAuthenticationResponse;
import lk.classfinder.api.dto.RefreshTokenRequest;
import lk.classfinder.api.dto.SignInrequest;
import lk.classfinder.api.dto.SignUpRequest;
import lk.classfinder.api.entity.User;
import lk.classfinder.api.services.AuthenticationService;
import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/api/v1/auth")

@RequiredArgsConstructor
public class AuthenticationController {
	
	private final AuthenticationService authenticationService;
	
	@PostMapping("/signup")
	public ResponseEntity<User> signup(@RequestBody SignUpRequest signUpRequest) {
		return ResponseEntity.ok(authenticationService.signup(signUpRequest));
	}
	
	@PostMapping("/signin")
	public ResponseEntity<JwtAuthenticationResponse> signup(@RequestBody SignInrequest signInRequest) {
		return ResponseEntity.ok(authenticationService.signIn(signInRequest));
	}
	
	
	@PostMapping("/refresh")
	public ResponseEntity<JwtAuthenticationResponse> refresh(@RequestBody RefreshTokenRequest refreshTokenRequest) {
		return ResponseEntity.ok(authenticationService.refreshToken(refreshTokenRequest));
	}
	
	
	

}
