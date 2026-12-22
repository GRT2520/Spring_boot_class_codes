package com.qsp.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.qsp.repository.Student_Repository;
import com.qsp.services.Student_service;

@Component
public class Read_Student_Runner implements CommandLineRunner{
	
	@Autowired
	private Student_service student_service;
	
	@Override
	public void run(String... args) throws Exception {
		String response = student_service.read_student(1);
		System.out.println(response);
		
	}
}
