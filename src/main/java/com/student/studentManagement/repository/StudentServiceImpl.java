package com.student.studentManagement.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.studentManagement.entity.Student;
import com.student.studentManagement.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
	private StudentRepository repo;
	

	@Override
	public Student addStudent(Student student) {
		
		return repo.save(student);
	}

	@Override
	public List<Student> getAllStudents() {
		
		return repo.findAll();
	}

	@Override
	public Student getStudentById(Long id) {
	
		return repo.findById(id)
				.orElseThrow(() -> new 
						RuntimeException("Student not found"));
	}

	@Override
	public Student updateStudent(Long id, Student student) {
	
		Student s = getStudentById(id);
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setAge(student.getAge());
		return repo.save(s);
	}

	@Override
	public void deleteStudent(Long id) {
		
		repo.deleteById(id);
		
	}

}
