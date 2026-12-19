package com.qsp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	@Value("${app.name}")
	private String name;
	
	@Value("${app.version}")
	private double version;
	
	@Value("${app.team}")
	private String team;

	@Override
	public String toString() {
		return "Demo [name=" + name + ", version=" + version + ", team=" + team + "]";
	}
}
