package com.qsp.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.qsp.entites.Student;
import com.qsp.services.Student_service;
//@Component
public class Update_Student_Runner implements CommandLineRunner {
	@Autowired
	private Student_service student_service;
	
	@Override
	public void run(String... args) throws Exception {
		Student s = new Student(1 , "grt" , 28 , 77 , "nkt");
		String response = student_service.update(s);
		System.out.println(response);
	}
	

}
