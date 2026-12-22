package com.qsp.services;

import com.qsp.entites.Student;

public interface Student_service {
	Student saveStudentService(Student student);
	String update(Student student);
	String read_student(Integer id);
}
