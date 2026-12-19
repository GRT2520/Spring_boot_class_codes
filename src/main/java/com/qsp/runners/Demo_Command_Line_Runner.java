package com.qsp.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.qsp.beans.Demo;

@Component
public class Demo_Command_Line_Runner implements CommandLineRunner{
	
	@Autowired
	private Demo demo;
	
	@Override
	public void run(String... args) throws Exception {
	      System.out.println(demo);
	}
}
