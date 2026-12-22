package com.qsp.service_implements;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qsp.entites.Student;
import com.qsp.repository.Student_Repository;
import com.qsp.services.Student_service;

import jakarta.transaction.Transactional;

@Service
public class Student_Service_Impl implements Student_service {
	
	@Autowired
	private Student_Repository student_repo;
	
	@Override
	@Transactional
	public Student saveStudentService(Student student) {
		Student saved_student = student_repo.save(student);
		return saved_student;
		
	}

	@Override
	@Transactional
	public String update(Student student) {
		if(student_repo.existsById(student.getId())) {
			student_repo.save(student);
			return "student updated : "+student.toString();
		}
		return "student not present with id" + student.getId();
	}

	@Override
	public String read_student(Integer id) {
		Optional<Student> optStudent = student_repo.findById(id);
		if(optStudent.isEmpty()) {
			return "student is not present with id"+id;
		}
		else {
			Student student = optStudent.get();
			return student.toString();
		}
	}
}
