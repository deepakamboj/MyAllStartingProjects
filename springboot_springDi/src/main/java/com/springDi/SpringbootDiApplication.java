package com.springDi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbootDiApplication {

	public static void main(String[] args) {
		
		ApplicationContext context =SpringApplication.run(SpringbootDiApplication.class, args);
		
		Customer obj = context.getBean(Customer.class);
		obj.purchase();
		obj.property();
		
	}

}
