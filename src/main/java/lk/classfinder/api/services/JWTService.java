package lk.classfinder.api.services;

import org.springframework.security.core.userdetails.UserDetails;
import java.util.Map;

public interface JWTService {

	String extractUsername(String token);

	String generateToken(UserDetails userDetails);

	boolean isTokenValid(String token, UserDetails userDetails);

	/**
	 * Corrected method signature to match the implementation.
	 * - Return type changed from Object to String.
	 * - First parameter changed from raw HashMap to Map<String, Object>.
	 * - Second parameter changed from User to UserDetails.
	 */
	String generateRefreshToken(Map<String, Object> extraClaims, UserDetails userDetails);

}
