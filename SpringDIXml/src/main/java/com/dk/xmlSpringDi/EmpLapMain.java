package com.dk.xmlSpringDi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmpLapMain {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("AppConfig.xml");
		Employee employee = (Employee) context.getBean("emp");
		System.out.println(employee.getAge());
		employee.code();

	}

}
