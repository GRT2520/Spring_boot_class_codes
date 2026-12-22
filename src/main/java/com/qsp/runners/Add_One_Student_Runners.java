package com.qsp.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.qsp.entites.Student;
import com.qsp.services.Student_service;

//@Component
public class Add_One_Student_Runners implements CommandLineRunner {
	
	@Autowired
	private Student_service s_service;
	
	@Override
	public void run(String... args) throws Exception {
		Student data = new Student(null , "Grt" , 22 , 75 ,"Bhubaneswar");
		System.out.println("Before saved" + data);
		Student saved = s_service.saveStudentService(data);
		System.out.println("After saved" + saved);
		
	}
}
