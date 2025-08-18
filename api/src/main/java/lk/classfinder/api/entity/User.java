package lk.classfinder.api.entity;

import java.util.Collection;
import java.util.List;



import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "user")
public class User implements UserDetails {
	
	@Id	
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	
	private String firstname;
	
	private String lastname;
	
	private String email;
	
	private String password;
	
	
	private Role role;


	
	//What permissions or roles does this user have?
	//.name() returns the enum’s string value
	//SimpleGrantedAuthority is a quick way to wrap your role strings into GrantedAuthority objects.
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority(role.name()));
	}


	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return email;
	}
	
	
	
	//Is the account still valid, or has it expired?
	//true → account is active and hasn’t expired.
	//false → account is expired, so the user cannot log in.
	@Override
    public boolean isAccountNonExpired() {
        return true;
    }

	
	//Meaning: Is the account unlocked?
	//true → account is not locked (user can log in).
	//false → account is locked (login attempts fail)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    //Are the user’s credentials (password) still valid?
    //true → password is still valid.
    //false → password expired, force the user to reset it
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    
    //Meaning: Is the account enabled at all?
    //true → user can log in normally.
    //false → account is disabled (login attempts fail).
    @Override
    public boolean isEnabled() {
        return true;
    }

}
