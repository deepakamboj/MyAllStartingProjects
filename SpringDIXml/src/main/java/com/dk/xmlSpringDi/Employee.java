package com.dk.xmlSpringDi;

import java.beans.ConstructorProperties;

public class Employee {
	int age;
	private Laptop laptop;

	@ConstructorProperties({ "age", "laptop" })
	public Employee(int age, Laptop laptop) {
		System.out.println("param constructor is created");
		this.age = age;
		this.laptop = laptop;
	}

	public Laptop getLaptop() {
		return laptop;
	}

	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {

		this.age = age;
	}

	public void code() {

		System.out.println("coding...");
		laptop.complie();
	}

}
