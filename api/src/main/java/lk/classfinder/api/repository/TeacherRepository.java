package lk.classfinder.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lk.classfinder.api.entity.Teacher;


@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long>{

}
