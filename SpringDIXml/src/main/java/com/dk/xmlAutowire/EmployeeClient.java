package com.dk.xmlAutowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeClient {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("InterfaceConfig.xml");

		Employee employee = context.getBean("empl", Employee.class);

		employee.code();
		System.out.println(employee.getAge());
	}

}
