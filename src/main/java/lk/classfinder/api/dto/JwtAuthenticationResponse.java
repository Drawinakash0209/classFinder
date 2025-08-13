package lk.classfinder.api.dto;

import lombok.Data;

@Data
public class JwtAuthenticationResponse {
	
	private String token;
	
	private String refreshToken;

}
