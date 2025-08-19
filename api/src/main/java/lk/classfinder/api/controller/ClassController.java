package lk.classfinder.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lk.classfinder.api.dto.ClassRequestDTO;
import lk.classfinder.api.entity.Class;

import lk.classfinder.api.services.ClassService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/classes")
@RequiredArgsConstructor
public class ClassController {
	
	
	private final ClassService classService;
	
	
	 /**
     * Endpoint to get all classes. This is public.
     * @return A list of all classes.
     */
	@GetMapping
	public ResponseEntity<List<Class>> getAllClasses() {
		List<Class> classes = classService.getAllClasses();
		return ResponseEntity.ok(classes);
	}
	
	/**
     * Endpoint for a teacher to add a new class. This should be protected.
     * @param classRequestDTO The details of the class to be added.
     * @return The newly created class.
     */
	
	@PostMapping
	public ResponseEntity<Class> addClass(@RequestBody ClassRequestDTO classRequestDTO) {
		Class newClass = classService.addClass(classRequestDTO);
		return ResponseEntity.ok(newClass);
	}

}
