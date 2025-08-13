package lk.classfinder.api.dto;

import lombok.Data;

@Data
public class SignUpRequest {
	
	private String firstName;
	
	private String lastname;
	
	private String email;
	
	private String password;

}
