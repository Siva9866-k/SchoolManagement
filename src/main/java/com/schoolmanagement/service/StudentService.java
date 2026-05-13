package com.schoolmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schoolmanagement.entity.Student;
import com.schoolmanagement.respository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository dao;
	
	public Student addStudent(Student stu) {
		return dao.save(stu);
	}
	
	public List<Student> getStudent(){
		return dao.findAll();
	}
	public Student getStudentById(Long id) {
		return dao.findById(id).get();
	}
	public Student updateStudent(Long id,Student stu) {
		Student s=dao.findById(id).orElseThrow(()->new RuntimeException("student not found"));
		s.setFirstName(stu.getFirstName());
		s.setLastName(stu.getLastName());
		s.setEnrollmentYear(stu.getEnrollmentYear());
		return dao.save(s);
	}
	public void deleteStudent(Long id) {
		dao.deleteById(id);
	}

}
