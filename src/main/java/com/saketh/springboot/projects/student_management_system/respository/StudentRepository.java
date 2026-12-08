package com.saketh.springboot.projects.student_management_system.respository;

import com.saketh.springboot.projects.student_management_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

/*
to perform CRUD operations for StudentRepo
@Repository
@Transactional already present in SimpleJpaRepository
 */
public interface StudentRepository extends JpaRepository<Student, Long> {
}
