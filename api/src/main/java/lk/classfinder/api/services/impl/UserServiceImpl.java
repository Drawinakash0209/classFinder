package lk.classfinder.api.services.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lk.classfinder.api.repository.UserRepository;
import lk.classfinder.api.services.UserService;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	
	
	@Override
	public UserDetailsService userDetailsService() {
		return new UserDetailsService() {
			
			@Override
			public UserDetails loadUserByUsername(String username){
				// TODO Auto-generated method stub
				return userRepository.findByemail(username)
						.orElseThrow(() -> new UsernameNotFoundException("User not found"));
			}
		};
	}
	
	

}
