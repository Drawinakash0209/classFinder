package lk.classfinder.api.services.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import lk.classfinder.api.dto.ClassRequestDTO;
import lk.classfinder.api.entity.Class;
import lk.classfinder.api.entity.Teacher;
import lk.classfinder.api.repository.ClassRepository;
import lk.classfinder.api.repository.TeacherRepository;
import lk.classfinder.api.services.ClassService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClassServiceImpl implements ClassService {

    private final ClassRepository classRepository;
    private final TeacherRepository teacherRepository;

    @Override
    public Class addClass(ClassRequestDTO classRequestDTO) {
        Teacher teacher = teacherRepository.findById(classRequestDTO.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found with ID: " + classRequestDTO.getTeacherId()));

        Class newClass = new Class();
        newClass.setTitle(classRequestDTO.getTitle());
        newClass.setSubject(classRequestDTO.getSubject());
        newClass.setGrade(classRequestDTO.getGrade());
        newClass.setLocation(classRequestDTO.getLocation());
        newClass.setTimeAndDays(classRequestDTO.getTimeAndDays());
        newClass.setPrice(classRequestDTO.getPrice());
        newClass.setDescription(classRequestDTO.getDescription());
        newClass.setTeacher(teacher);

        // FIX: Calling the correct setter methods with the corrected DTO fields
        newClass.setClassType(classRequestDTO.getClassType());
        newClass.setClassLanguage(classRequestDTO.getClassLanguage());

        return classRepository.save(newClass);
    }

    @Override
    public List<Class> getAllClasses() {
        return classRepository.findAll();
    }
}
