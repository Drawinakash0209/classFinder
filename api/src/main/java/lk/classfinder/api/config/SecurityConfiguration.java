package lk.classfinder.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lk.classfinder.api.entity.Role;
import lk.classfinder.api.services.UserService;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {
	
	private final JwtAuthenticatorFilter jwtAuthenticatorFilter;
	private final UserService userService;
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // Add throws Exception
	    http.csrf(AbstractHttpConfigurer::disable)
	            .authorizeHttpRequests(request -> request.requestMatchers("/api/v1/auth/**")
	                    .permitAll()
	                    .requestMatchers("/api/v1/admin/**").hasAnyAuthority(Role.ADMIN.name())
	                    .requestMatchers("/api/v1/user/**").hasAnyAuthority(Role.USER.name())
	                    .anyRequest().authenticated())
	            .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	            .authenticationProvider(authencationProvider()) // Note: Typo in method name
	            .addFilterBefore(jwtAuthenticatorFilter, UsernamePasswordAuthenticationFilter.class);

	    return http.build(); // <-- This line is required
	}
	
	@Bean
	public AuthenticationProvider authencationProvider() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		authenticationProvider.setUserDetailsService(userService.userDetailsService());
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		return authenticationProvider;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		// TODO Auto-generated method stub
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

}
