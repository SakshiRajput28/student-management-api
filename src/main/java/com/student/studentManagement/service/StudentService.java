package com.student.studentManagement.service;

import java.util.List;

import com.student.studentManagement.entity.Student;

public interface StudentService {
	
	Student addStudent(Student student);
	
	List<Student> getAllStudents();
	
	Student getStudentById(Long id);
	
	Student updateStudent(Long id, Student student);
	
	void deleteStudent(Long id);
	

}
