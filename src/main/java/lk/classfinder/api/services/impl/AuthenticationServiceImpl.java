package lk.classfinder.api.services.impl;

import java.util.HashMap;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lk.classfinder.api.dto.JwtAuthenticationResponse;
import lk.classfinder.api.dto.RefreshTokenRequest;
import lk.classfinder.api.dto.SignInrequest;
import lk.classfinder.api.dto.SignUpRequest;
import lk.classfinder.api.entity.Role;
import lk.classfinder.api.entity.User;
import lk.classfinder.api.repository.UserRepository;
import lk.classfinder.api.services.AuthenticationService;
import lk.classfinder.api.services.JWTService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService{

	
	private final UserRepository userRepository;
	
	private final PasswordEncoder passwordEncoder;
	
	private final AuthenticationManager authenticationManager;
	
	public User signup(SignUpRequest signUpRequest) {
		
		User user = new User();
		user.setFirstname(signUpRequest.getFirstName());
		user.setFirstname(signUpRequest.getLastname());
		user.setEmail(signUpRequest.getEmail());
		user.setRole(Role.USER); // default role is USER
		user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
		
		return userRepository.save(user);
	}
	
	
private final JWTService jwtService;
	public JwtAuthenticationResponse signIn(SignInrequest signInRequest) {
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
				signInRequest.getEmail(), 
				signInRequest.getPassword()));
		var user = userRepository.findByemail(signInRequest.getEmail())
				.orElseThrow(() -> new RuntimeException("User not found with email: " + signInRequest.getEmail()));
		
		var jwt = jwtService.generateToken(user);
		
		var refreshToken = jwtService.generateRefreshToken(new HashMap<>(), user);
		
		JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
		
		jwtAuthenticationResponse.setToken(jwt);
		jwtAuthenticationResponse.setRefreshToken(refreshToken);
		
		return jwtAuthenticationResponse;
	}
	
	
	public JwtAuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
		String userEmail = jwtService.extractUsername(refreshTokenRequest.getToken());
		User user = userRepository.findByemail(userEmail).orElseThrow();
		
		// CORRECTED: Removed the '!' from the condition.
		// The code now correctly checks if the token IS valid.
		if(jwtService.isTokenValid(refreshTokenRequest.getToken(), user)) {
			var jwt = jwtService.generateToken(user);
			
			JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
			
			jwtAuthenticationResponse.setToken(jwt);
			jwtAuthenticationResponse.setRefreshToken(refreshTokenRequest.getToken());
			
			return jwtAuthenticationResponse;
		}
		
		// If the token is invalid, nothing is returned.
		// Consider throwing an exception here for better error handling.
		return null;
	}

}
