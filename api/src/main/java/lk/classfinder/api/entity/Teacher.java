package lk.classfinder.api.entity;

import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "teacher")
public class Teacher {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
    // A Teacher is linked to a single User account.
    // If the User is deleted, the associated Teacher profile should also be deleted (CascadeType.ALL).
	@OneToOne
	@JoinColumn(name = "user_id", referencedColumnName = "id")
	private User user;
	
	
	// A Teacher can have many classes.
	// 'mappedBy = "teacher"' means the 'teacher' field in the Class entity manages this relationship.
	@OneToMany(mappedBy = "teacher")
	private List<Class> classes;	
	
	@Column(nullable = false)
	private String ContactNumber;
	private String profilePictureUrl;
	private String qualification;
	
	
	@Column(columnDefinition = "TEXT")
	private String bio;
	
	private boolean isVerified = false;
	

	

}
