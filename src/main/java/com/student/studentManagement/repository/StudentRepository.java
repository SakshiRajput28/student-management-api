package com.student.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.studentManagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
