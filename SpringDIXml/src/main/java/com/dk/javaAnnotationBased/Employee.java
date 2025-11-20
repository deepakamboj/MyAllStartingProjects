package com.dk.javaAnnotationBased;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Employee {
	
	@Value("21")
	private int age;
	@Autowired
	private Computer com;
	
	
	@Autowired
	public Employee(Computer computer) {
		this.com =computer;
		System.out.println("Constructor injection");
	}
	
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Computer getCom() {
		return com;
	}
	@Autowired
	@Qualifier("laptop")
	public void setCom(Computer com) {
		this.com = com;
		System.out.println("setter injection");
	}
	
	public void code() {
		System.out.println("Coding....");
		com.compile();
	}


}
