package lk.classfinder.api.services.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lk.classfinder.api.services.JWTService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JWTServicesImpl implements JWTService {
	
	@Value("${jwt.secret}")
	private String jwtSecret; // This should be set in application.properties or environment variables

	/**
	 * Generates a JWT token for the given user details.
	 *
	 * @param userDetails the user details for which the token is to be generated
	 * @return the generated JWT token
	 */
	public String generateToken(UserDetails userDetails) {
		return Jwts.builder().setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
				.signWith(getSigninKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	/**
	 * Generates a refresh token.
	 *
	 * @param extraClaims   extra claims to include in the token
	 * @param userDetails   the user details for which the token is to be generated
	 * @return the generated refresh token
	 */
	@Override
	// CORRECTED: Changed return type from Object to String for better type safety.
	// You must also change this in the JWTService interface.
	public String generateRefreshToken(Map<String, Object> extraClaims, UserDetails userDetails) {
		return Jwts.builder().setClaims(extraClaims).setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				// CORRECTED: The comment now accurately reflects the 7-day expiration time.
				.setExpiration(new Date(System.currentTimeMillis() + 604800000)) // 7 days
				.signWith(getSigninKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	/**
	 * Validates the JWT token.
	 *
	 * @param token       the JWT token to validate
	 * @param userDetails the user details to validate against
	 * @return true if the token is valid, false otherwise
	 */
	public boolean isTokenValid(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	/**
	 * Extracts the username (subject) from the JWT token.
	 *
	 * @param token the JWT token from which to extract the username
	 * @return the username extracted from the token
	 */
	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}

	private boolean isTokenExpired(String token) {
		return extractClaim(token, Claims::getExpiration).before(new Date());
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder().setSigningKey(getSigninKey()).build().parseClaimsJws(token).getBody();
	}

	private Key getSigninKey() {
		// CORRECTED: Added a security warning. This key should not be hardcoded.
		// TODO: SECURITY RISK - Move this secret key to a secure configuration file (e.g., application.properties).
		// The key should also be at least 32 bytes (256 bits) for HS256.
		byte[] key = Decoders.BASE64.decode(jwtSecret);
		return Keys.hmacShaKeyFor(key);
	}
}