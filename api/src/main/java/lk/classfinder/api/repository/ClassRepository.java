package lk.classfinder.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import lk.classfinder.api.entity.Class;


@Repository
public interface ClassRepository extends JpaRepository<Class, Long> {

}
