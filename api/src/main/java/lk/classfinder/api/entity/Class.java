package lk.classfinder.api.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "class")
public class Class {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	private String title;
	private String subject;
	private String grade;
	private String locaation;
	private String timeAndDays;
	
	private double price;
	
	@Column(columnDefinition = "TEXT")
	private String description;
	
	
	@Enumerated(EnumType.STRING)
	private ClassType classType; // ONLINE or OFFLINE
	
	@Enumerated(EnumType.STRING)
	private ClassLanguage classLanguage; // ENGLISH or SINHALA
	
	
	@ManyToOne
	@JoinColumn(name = "teacher_id", nullable = false)
	private Teacher teacher; // A Class is linked to a single Teacher.
	
	
	public enum ClassType {
		ONLINE,
		OFFLINE
	}
	
	public enum ClassLanguage {
		ENGLISH,
		SINHALA,
		TAMIL
	}
}
