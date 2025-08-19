package lk.classfinder.api.services;

import java.util.List;

import lk.classfinder.api.dto.ClassRequestDTO;
import lk.classfinder.api.entity.Class;

public interface ClassService {
	
	Class addClass(ClassRequestDTO classRequestDTO);
	
	List<Class> getAllClasses();

}
