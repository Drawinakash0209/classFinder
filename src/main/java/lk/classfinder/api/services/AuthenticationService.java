package lk.classfinder.api.services;

import lk.classfinder.api.dto.JwtAuthenticationResponse;
import lk.classfinder.api.dto.RefreshTokenRequest;
import lk.classfinder.api.dto.SignInrequest;
import lk.classfinder.api.dto.SignUpRequest;
import lk.classfinder.api.entity.User;

public interface AuthenticationService {
	
	
	User signup(SignUpRequest signUpRequest);
	
	JwtAuthenticationResponse signIn(SignInrequest signInRequest);
	
	JwtAuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

}
